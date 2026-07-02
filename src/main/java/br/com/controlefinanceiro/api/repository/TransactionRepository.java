package br.com.controlefinanceiro.api.repository;

import br.com.controlefinanceiro.api.model.entity.Transaction;
import br.com.controlefinanceiro.api.model.enums.TransactionCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository <Transaction, Long> {

    List<Transaction> findByCategory(TransactionCategory category);
}
