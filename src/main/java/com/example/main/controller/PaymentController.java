package com.example.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.main.models.TransactionRequest;
import com.example.main.service.TransactionService;

@RestController
@RequestMapping("/v1/webhooks")
public class PaymentController {
    @Autowired
    TransactionService transactionService;

    @PostMapping("/transactions")
    public ResponseEntity<Void> receiveWebhook(@RequestBody TransactionRequest transactionRequest) {
        transactionService.saveTransaction(transactionRequest);
        return ResponseEntity.accepted().build();
    }

}
