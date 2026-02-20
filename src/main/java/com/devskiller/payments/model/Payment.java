package com.devskiller.payments.model;

import com.devskiller.payments.dto.NewPaymentDto;

import java.util.Date;
import java.util.UUID;

public class Payment {
    private UUID id;
    private CardProcessor cardProcessor;
    private String accountNo;
    private Long amount;
    private PaymentStatus status;
    private Long timestamp;

    public Payment toEntity(NewPaymentDto dto) {

        Payment payment = new Payment();

        payment.setId(UUID.randomUUID());
        payment.setAccountNo(dto.getAccountNo());
        payment.setAmount(dto.getAmount());
        payment.setCardProcessor(dto.getCardProcessor());
        payment.setStatus(PaymentStatus.APPROVED);
        payment.setTimestamp(System.currentTimeMillis());

        return payment;
    }

    public Payment() {
    }

    public Payment(UUID id, CardProcessor cardProcessor, String accountNo, Long amount, PaymentStatus status, Long timestamp) {
        this.id = id;
        this.cardProcessor = cardProcessor;
        this.accountNo = accountNo;
        this.amount = amount;
        this.status = status;
        this.timestamp = timestamp;
    }

    public Payment(NewPaymentDto dto) {
        this.id = UUID.randomUUID();
        this.cardProcessor = dto.getCardProcessor();
        this.accountNo = dto.getAccountNo();
        this.amount = dto.getAmount();
        this.status = PaymentStatus.PROCESSING;
        this.timestamp = new Date().getTime();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public CardProcessor getCardProcessor() {
        return cardProcessor;
    }

    public void setCardProcessor(CardProcessor cardProcessor) {
        this.cardProcessor = cardProcessor;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
}
