package com.example.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.main.models.TransactionEntity;
import com.example.main.repository.TransactionRepository;

@RestController
@RequestMapping("/v1/transactions")
public class TransactionController {
    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("/{transactionId}")
    public List<TransactionEntity> getTransactions(@PathVariable String transactionId) {
        return transactionRepository.findByTransactionId(transactionId);
    }
}
