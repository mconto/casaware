package com.devskiller.payments.dto;

public class BalanceUpdateRequestDto {
    private String accountNo;
    private Long amount;

    public BalanceUpdateRequestDto(NewPaymentDto dto) {
        this.accountNo = dto.getAccountNo();
        this.amount = dto.getAmount();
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
