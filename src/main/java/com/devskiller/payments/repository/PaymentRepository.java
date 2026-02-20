package com.devskiller.payments.repository;

import com.couchbase.client.java.query.QueryScanConsistency;
import com.devskiller.payments.model.Payment;
import org.springframework.data.couchbase.repository.ScanConsistency;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {
    Payment save(Payment payment);

    Optional<Payment> findById(UUID id);

    @ScanConsistency(query = QueryScanConsistency.REQUEST_PLUS)
    List<Payment> findByAccountNo(String accountNo);
}
