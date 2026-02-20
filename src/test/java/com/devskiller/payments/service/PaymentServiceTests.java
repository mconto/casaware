package com.devskiller.payments.service;

import com.devskiller.payments.dto.NewPaymentDto;
import com.devskiller.payments.dto.PaymentDto;
import com.devskiller.payments.exception.NotEnoughFundsException;
import com.devskiller.payments.exception.PaymentProcessingException;
import com.devskiller.payments.model.CardProcessor;
import com.devskiller.payments.model.Payment;
import com.devskiller.payments.model.PaymentStatus;
import com.devskiller.payments.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.devskiller.payments.model.CardProcessor.MASTERCARD;
import static com.devskiller.payments.model.PaymentStatus.PROCESSING;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpMethod.PUT;

@SpringBootTest
class PaymentServiceTests {
    private static final UUID TEST_UUID = UUID.randomUUID();
    private static final String TEST_ACCOUNT_NO = "1234567890";
    private static final CardProcessor TEST_CARD_PROCESSOR = MASTERCARD;
    private static final PaymentStatus TEST_PAYMENT_STATUS = PROCESSING;
    private static final Long TEST_AMOUNT = 15000L;
    private static final Long TEST_DATE = new Date().getTime();

    @SpyBean
    private PaymentService service;
    @MockBean
    private PaymentRepository repository;
    @MockBean
    private RestTemplate restTemplate;
    @Value("${services.account.url}")
    private String accountServiceUrl;

    @BeforeEach
    void beforeEach() {
        Payment payment = payment();
        when(repository.save(any())).thenReturn(payment);
        when(repository.findById(payment.getId())).thenReturn(Optional.of(payment));
        when(repository.findByAccountNo(any())).thenReturn(List.of(payment));
    }

    @Test
    void shouldReturnPaymentsByAccountNo() {
        List<PaymentDto> result = service.getAccountPayments(TEST_ACCOUNT_NO);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(TEST_UUID);
        assertThat(result.get(0).getAccountNo()).isEqualTo(TEST_ACCOUNT_NO);
        assertThat(result.get(0).getCardProcessor()).isEqualTo(TEST_CARD_PROCESSOR);
        assertThat(result.get(0).getStatus()).isEqualTo(TEST_PAYMENT_STATUS);
        verify(repository).findByAccountNo(TEST_ACCOUNT_NO);
    }

    @Test
    void shouldReturnIdAfterSuccessfullyAddingNewPayment() {
        when(restTemplate.exchange(eq(accountServiceUrl + "/" + payment().getAccountNo()), eq(PUT), any(), eq(Void.class)))
                .thenReturn(new ResponseEntity<>(HttpStatus.OK));

        UUID result = service.processPayment(newPaymentDto());

        assertThat(result).isEqualTo(payment().getId());
    }

    @Test
    void shouldThrowNotEnoughFundsExceptionOn422ResponseFromAccountService() {
        when(restTemplate.exchange(eq(accountServiceUrl + "/" + payment().getAccountNo()), eq(PUT), any(), eq(Void.class)))
                .thenReturn(new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY));

        Throwable exception = catchThrowable(() -> service.processPayment(newPaymentDto()));
        assertThat(exception).isInstanceOf(NotEnoughFundsException.class);
    }

    @Test
    void shouldThrowPaymentProcessingExceptionOnUnknownResponseFromAccountService() {
        when(restTemplate.exchange(eq(accountServiceUrl + "/" + payment().getAccountNo()), eq(PUT), any(), eq(Void.class)))
                .thenReturn(new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR));

        Throwable exception = catchThrowable(() -> service.processPayment(newPaymentDto()));
        assertThat(exception).isInstanceOf(PaymentProcessingException.class);
    }

    private Payment payment() {
        return new Payment(TEST_UUID, TEST_CARD_PROCESSOR, TEST_ACCOUNT_NO, TEST_AMOUNT, TEST_PAYMENT_STATUS, TEST_DATE);
    }

    private NewPaymentDto newPaymentDto() {
        return new NewPaymentDto(TEST_CARD_PROCESSOR, TEST_ACCOUNT_NO, TEST_AMOUNT);
    }

}
