package com.devskiller.payments.dto;

import com.devskiller.payments.model.CardProcessor;
import com.devskiller.payments.model.Payment;
import com.devskiller.payments.model.PaymentStatus;

import java.util.UUID;


public class PaymentDto {
    private UUID id;
    private CardProcessor cardProcessor;
    private String accountNo;
    private Long amount;
    private PaymentStatus status;
    private Long timestamp;

    public PaymentDto() {
    }

    public PaymentDto(Payment payment) {
        this.id = payment.getId();
        this.cardProcessor = payment.getCardProcessor();
        this.accountNo = payment.getAccountNo();
        this.amount = payment.getAmount();
        this.status = payment.getStatus();
        this.timestamp = payment.getTimestamp();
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
