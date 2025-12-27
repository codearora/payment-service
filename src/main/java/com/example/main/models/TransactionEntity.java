package com.example.main.models;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "transactions", uniqueConstraints = @UniqueConstraint(columnNames = { "transactionId" }))
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonProperty("transaction_id")
    private String transactionId;
    @JsonProperty("source_account")
    private String sourceAccount;
    @JsonProperty("destination_account")
    private String destinationAccount;
    private Double amount;
    private String currency;
    private String status;
    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("processed_at")
    private Instant processedAt;
}
