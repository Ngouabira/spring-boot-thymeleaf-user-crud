package com.ecpi.cours_spring_2.service;

import com.ecpi.cours_spring_2.model.Transaction;
import com.ecpi.cours_spring_2.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private TransactionRepository transactionRepository;

    public List<Transaction> findAll(){
        return transactionRepository.findAll();
    }

    public Transaction create(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    public Transaction update(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    public void delete(Long id){
        transactionRepository.deleteById(id);
    }

    public Optional<Transaction> find(Long id){
        return transactionRepository.findById(id);
    }
}
