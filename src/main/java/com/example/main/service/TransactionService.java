package com.example.main.service;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.main.models.TransactionEntity;
import com.example.main.models.TransactionRequest;
import com.example.main.repository.TransactionRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    @Async
    @Transactional
    public void saveTransaction(TransactionRequest transactionRequest) {
        if (transactionRepository.transactionExists(transactionRequest.getTransactionId())) {
            return;
        }

        TransactionEntity transactionEntity = new TransactionEntity();
        transactionEntity.setTransactionId(transactionRequest.getTransactionId());
        transactionEntity.setSourceAccount(transactionRequest.getSourceAccount());
        transactionEntity.setDestinationAccount(transactionRequest.getDestinationAccount());
        transactionEntity.setAmount(transactionRequest.getAmount());
        transactionEntity.setCurrency(transactionRequest.getCurrency());
        transactionEntity.setStatus("PROCESSING");
        transactionEntity.setCreatedAt(Instant.now());

        transactionRepository.save(transactionEntity);
        try {
            Thread.sleep(30_000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            log.warn("Transaction processing interrupted", e);
            return;
        }
        transactionEntity.setStatus("PROCESSED");
        transactionEntity.setProcessedAt(Instant.now());
        transactionRepository.save(transactionEntity);

    }
}
