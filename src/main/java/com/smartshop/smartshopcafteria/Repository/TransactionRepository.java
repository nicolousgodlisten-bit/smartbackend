package com.smartshop.smartshopcafteria.Repository;

import com.smartshop.smartshopcafteria.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository
extends JpaRepository<Transaction,Long> {

    Optional<TransactionRepository> findByTransactionDate(Double transactionDate);
    Optional<TransactionRepository>findByStudentsName(String studentsName);
    Optional<TransactionRepository>findByProductName(String productName);
}

