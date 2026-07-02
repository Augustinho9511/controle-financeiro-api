package br.com.controlefinanceiro.api.service;

import br.com.controlefinanceiro.api.model.DTOs.FinancialSummary;
import br.com.controlefinanceiro.api.model.DTOs.TransactionRequest;
import br.com.controlefinanceiro.api.model.DTOs.TransactionResponse;
import br.com.controlefinanceiro.api.model.entity.Transaction;
import br.com.controlefinanceiro.api.model.enums.TransactionCategory;
import br.com.controlefinanceiro.api.model.enums.TransactionType;
import br.com.controlefinanceiro.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    public final TransactionRepository repository;

    public TransactionService(TransactionRepository repository){
        this.repository = repository;
    }
    public TransactionResponse createTransaction(TransactionRequest request){
        Transaction transaction = new Transaction();
        transaction.setDescription(request.description());
        transaction.setAmount(request.amount());
        transaction.setDate(request.date());
        transaction.setType(request.type());
        transaction.setCategory(request.category());

        Transaction savedTransaction = repository.save(transaction);
        return mapToResponse(savedTransaction);
    }

    public List<TransactionResponse> getAllTransactions(){
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TransactionResponse> getTransactionsByCategory(TransactionCategory category){
        return repository.findByCategory(category).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public FinancialSummary calculateSummary() {
        List<Transaction> allTransactions = repository.findAll();

        BigDecimal totalIncome = allTransactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = allTransactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal balance = totalIncome.subtract(totalExpense);

        return new FinancialSummary(totalIncome, totalExpense, balance);
    }


    private TransactionResponse mapToResponse(Transaction savedTransaction) {
        return new TransactionResponse(
                savedTransaction.getId(),
                savedTransaction.getDescription(),
                savedTransaction.getAmount(),
                savedTransaction.getDate(),
                savedTransaction.getType(),
                savedTransaction.getCategory()
        );
    }
}
