package br.com.controlefinanceiro.api.controller;


import br.com.controlefinanceiro.api.model.DTOs.FinancialSummary;
import br.com.controlefinanceiro.api.model.DTOs.TransactionRequest;
import br.com.controlefinanceiro.api.model.DTOs.TransactionResponse;
import br.com.controlefinanceiro.api.model.enums.TransactionCategory;
import br.com.controlefinanceiro.api.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {


    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> create(@Valid @RequestBody TransactionRequest request) {
        TransactionResponse response = service.createTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAll() {
        List<TransactionResponse> responses = service.getAllTransactions();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<TransactionResponse>> getByCategory(@PathVariable TransactionCategory category) {
        List<TransactionResponse> responses = service.getAllTransactions();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/summary")
    public ResponseEntity<FinancialSummary> getSummary() {
        FinancialSummary summary = service.calculateSummary();
        return ResponseEntity.ok(summary);
    }
}
