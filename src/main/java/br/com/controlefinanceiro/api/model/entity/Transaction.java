package br.com.controlefinanceiro.api.model.entity;


import br.com.controlefinanceiro.api.model.enums.TransactionCategory;
import br.com.controlefinanceiro.api.model.enums.TransactionType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String description;

    BigDecimal amount;

    LocalDate date;

    TransactionType type;

    TransactionCategory category;


}
