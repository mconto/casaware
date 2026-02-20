package com.devskiller.payments.utils;

import com.devskiller.payments.dto.NewPaymentDto;
import com.devskiller.payments.model.Payment;
import com.devskiller.payments.model.PaymentStatus;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class PaymentMapper {

        public static Payment toEntityPayment(NewPaymentDto dto) {

            Payment payment = new Payment();

            payment.setId(UUID.randomUUID());
            payment.setCardProcessor(dto.getCardProcessor());
            payment.setAccountNo(dto.getAccountNo());
            payment.setAmount(dto.getAmount());

            payment.setStatus(PaymentStatus.APPROVED);
            payment.setTimestamp(System.currentTimeMillis());

            return payment;
        }
}
