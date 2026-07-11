package by.javaguru.jdmik19.promotionservice.accountingservice;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import by.javaguru.jdmik19.promotionservice.api.exception.AllocatingBudgetException;
import by.javaguru.jdmik19.promotionservice.usecasses.annotation.RemoteClientTest;
import by.javaguru.jdmik19.promotionservice.util.AccountingTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.testcontainers.shaded.org.checkerframework.checker.nullness.qual.NonNull;

import static au.com.dius.pact.consumer.dsl.LambdaDsl.newJsonBody;
import static by.javaguru.jdmik19.promotionservice.accountingservice.AccountingRestClient.ACCOUNTING_SERVICE_URL;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@RemoteClientTest
@PactTestFor(providerName = "jdmik19.v.nesterenko.accounting.service")
@ExtendWith(PactConsumerTestExt.class)
@Import(AccountingRestClient.class)
public class AccountingClientPactTest {

    public static final String CONSUMER_NAME = "jdmik19.v.nesterenko.promotion.service";

    @Autowired
    private AccountingRestClient accountingClient;

    @BeforeEach
    void setup(@NonNull MockServer mockServer) {
        ReflectionTestUtils.setField(accountingClient, "accountingServiceBaseUrl", mockServer.getUrl());
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact allocateBudgetSuccess(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is ready to allocate budget")
                .uponReceiving("A valid request for allocation budget")
                .path(ACCOUNTING_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 2)
                                .stringType("type", "promotion")
                                .numberType("budget", 10000))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body.numberType("id", 1)
                                .numberType("requestId", 1)
                                .booleanValue("allocated", true))
                        .build())
                .toPact(V4Pact.class);
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact allocateBudgetFailed(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is NOT ready to allocate budget")
                .uponReceiving("A valid request to allocate budget")
                .path(ACCOUNTING_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 2)
                                .stringType("type", "promotion")
                                .numberType("budget", 10000))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body.booleanValue("allocated", false))
                        .build())
                .toPact(V4Pact.class);
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact allocateBudgetBadRequest(@NonNull PactDslWithProvider builder) {
        return builder.uponReceiving("An invalid request to allocate budget")
                .path(ACCOUNTING_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 123)
                                .stringType("type", "promotion")
                                .numberType("budget", 500))
                        .build())
                .willRespondWith()
                .status(HttpStatus.BAD_REQUEST.value())
                .body(newJsonBody((body) -> body.stringType("budget", "Minimal is 1000"))
                        .build())
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "allocateBudgetSuccess")
    void allocateBudgetShouldReturnCreatedWhenValidRequest() {
        // Given
        var accountingRequestDto = AccountingTestData.ACCOUNTING_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var accountingResponseDto = AccountingTestData.ACCOUNTING_RESPONSE_DTO;

        // When
        var result = accountingClient.allocateBudget(accountingRequestDto);

        // Then
        assertThat(result).isEqualTo(accountingResponseDto);
    }

    @Test
    @PactTestFor(pactMethod = "allocateBudgetFailed")
    void allocateBudgetShouldReturnNotCreatedWhenInvalidRequest() {
        // Given
        var accountingRequestDto = AccountingTestData.ACCOUNTING_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var accountingResponseDto = AccountingTestData.ACCOUNTING_RESPONSE_NOT_CREATED_DTO;

        // When
        var result = accountingClient.allocateBudget(accountingRequestDto);

        // Then
        assertThat(result).isEqualTo(accountingResponseDto);
    }

    @Test
    @PactTestFor(pactMethod = "allocateBudgetBadRequest")
    void allocateBudgetShouldThrowExceptionWhenInvalidRequest() {
        // Given
        var invalidAccountingRequestDto = AccountingTestData.ACCOUNTING_REQUEST_INVALID_DTO;

        // When & Then
        assertThatThrownBy(() -> accountingClient.allocateBudget(invalidAccountingRequestDto))
                .isInstanceOf(AllocatingBudgetException.class);
    }
}
