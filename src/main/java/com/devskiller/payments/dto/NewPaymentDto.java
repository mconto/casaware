package com.devskiller.payments.dto;

import com.devskiller.payments.model.CardProcessor;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class NewPaymentDto {
    @NotNull
    private CardProcessor cardProcessor;
    @NotBlank
    private String accountNo;
    @Min(value = 1)
    private Long amount;

    public NewPaymentDto(CardProcessor cardProcessor, String accountNo, Long amount) {
        this.cardProcessor = cardProcessor;
        this.accountNo = accountNo;
        this.amount = amount;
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
}