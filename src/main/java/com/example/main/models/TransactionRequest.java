package com.example.main.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionRequest {
    @JsonProperty("transaction_id")
    private String transactionId;
    @JsonProperty("source_account")
    private String sourceAccount;
    @JsonProperty("destination_account")
    private String destinationAccount;
    private Double amount;
    private String currency;
}
