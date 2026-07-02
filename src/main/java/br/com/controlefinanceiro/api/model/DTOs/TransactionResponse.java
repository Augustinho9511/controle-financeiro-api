package br.com.controlefinanceiro.api.model.DTOs;

import br.com.controlefinanceiro.api.model.enums.TransactionCategory;
import br.com.controlefinanceiro.api.model.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponse(

        Long id,

        @NotBlank
        String description,

        @NotNull
        @Positive
        BigDecimal amount,

        @NotNull
        LocalDate date,

        @NotNull
        TransactionType type,

        @NotNull
        TransactionCategory category
) {
}
