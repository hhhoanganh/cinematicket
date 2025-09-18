package com.cinema.repository;
import com.cinema.entity.Payment;
import com.cinema.entity.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByPaymentStatus(PaymentStatus status);
    Optional<Payment> findByTransactionId(String transactionId);
}