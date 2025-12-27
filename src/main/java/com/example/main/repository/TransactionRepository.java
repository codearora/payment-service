package com.example.main.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.main.models.TransactionEntity;
import com.example.main.models.TransactionRequest;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
    @Query("Select count(t)>0 from TransactionEntity t where t.transactionId=:transactionId")
    public boolean transactionExists(@Param("transactionId") String transactionId);

    @Query("Select t from TransactionEntity t where t.transactionId = :transactionId and t.status='PROCESSED'")
    public List<TransactionEntity> findByTransactionId(@Param("transactionId") String transactionId);
}
