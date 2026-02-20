package com.devskiller.payments.service;

import com.devskiller.payments.dto.NewPaymentDto;
import com.devskiller.payments.dto.PaymentDto;
import com.devskiller.payments.exception.NotEnoughFundsException;
import com.devskiller.payments.exception.PaymentProcessingException;
import com.devskiller.payments.model.Payment;
import com.devskiller.payments.repository.PaymentRepository;
import com.devskiller.payments.utils.PaymentMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RestTemplate restTemplate;
    @Value("${services.account.url}")
    private String accountServiceUrl;
    private final ObjectMapper objectMapper;

    public PaymentService(PaymentRepository paymentRepository, RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.paymentRepository = paymentRepository;
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public UUID processPayment(NewPaymentDto newPaymentDto) {

        ResponseEntity<Void> response = restTemplate.exchange(accountServiceUrl + "/" + newPaymentDto.getAccountNo(), HttpMethod.PUT, new HttpEntity<>(newPaymentDto),Void.class);

        HttpStatus status = response.getStatusCode();

        if (status == HttpStatus.OK) {

            Payment payment = PaymentMapper.toEntityPayment(newPaymentDto);
            Payment savedPayment = paymentRepository.save(payment);

            return savedPayment.getId();
        }

        if (status == HttpStatus.UNPROCESSABLE_ENTITY) {
            throw new NotEnoughFundsException("Not enough funds");
        }

        throw new PaymentProcessingException("Unexpected error from account service");
    }


    public List<PaymentDto> getAccountPayments(String accountNo) {
        List<Payment>  paymentList = paymentRepository.findByAccountNo(accountNo);
        List<PaymentDto> paymentDtoList = objectMapper.convertValue(
                paymentList,
                new TypeReference<List<PaymentDto>>() {}
        );
        return paymentDtoList;
    }

}
