package com.ecpi.cours_spring_2.repository;

import com.ecpi.cours_spring_2.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
