package br.com.controlefinanceiro.api.model.DTOs;

import java.math.BigDecimal;

public record FinancialSummary(

        BigDecimal totalIncome,
        BigDecimal totalExpense,
        BigDecimal balance
) {
}
