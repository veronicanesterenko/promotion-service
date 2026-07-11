package by.javaguru.jdmik19.promotionservice.securityservice;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import by.javaguru.jdmik19.promotionservice.api.exception.SecurityCheckException;
import by.javaguru.jdmik19.promotionservice.usecasses.annotation.RemoteClientTest;
import by.javaguru.jdmik19.promotionservice.util.SecurityTestData;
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
import static by.javaguru.jdmik19.promotionservice.securityservice.SecurityRestClient.SECURITY_SERVICE_URL;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@RemoteClientTest
@PactTestFor(providerName = "jdmik19.v.nesterenko.security.service")
@ExtendWith(PactConsumerTestExt.class)
@Import(SecurityRestClient.class)
public class SecurityClientPactTest {

    public static final String CONSUMER_NAME = "jdmik19.v.nesterenko.promotion.service";

    @Autowired
    private SecurityRestClient securityClient;

    @BeforeEach
    void setup(@NonNull MockServer mockServer) {
        ReflectionTestUtils.setField(securityClient, "securityServiceBaseUrl", mockServer.getUrl());
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact securityCheckSuccess(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is ready to check security")
                .uponReceiving("A valid request for check security")
                .path(SECURITY_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 2)
                                .stringType("type", "promotion")
                                .stringType("name", "Petr")
                                .stringType("surname", "Petrov")
                                .stringType("cvUuid", "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body.numberType("id", 1)
                                .numberType("requestId", 1)
                                .booleanValue("passed", true))
                        .build())
                .toPact(V4Pact.class);
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact securityCheckFailed(@NonNull PactDslWithProvider builder) {
        return builder.given("Provider is NOT ready to check security")
                .uponReceiving("A valid request for check security")
                .path(SECURITY_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 2)
                                .stringType("type", "promotion")
                                .stringType("name", "Petr")
                                .stringType("surname", "Petrov")
                                .stringType("cvUuid", "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                        .build())
                .willRespondWith()
                .status(HttpStatus.CREATED.value())
                .body(newJsonBody((body) -> body.booleanValue("passed", false)).build())
                .toPact(V4Pact.class);
    }

    @Pact(consumer = CONSUMER_NAME)
    public V4Pact securityCheckBadRequest(@NonNull PactDslWithProvider builder) {
        return builder.uponReceiving("An invalid request to check security")
                .path(SECURITY_SERVICE_URL)
                .method(HttpMethod.POST.name())
                .headers("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(newJsonBody((body) -> body.numberType("requestId", 1)
                                .stringType("type", "kj")
                                .stringType("name", "")
                                .stringType("surname", "Petrov")
                                .stringType("cvUuid", "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                        .build())
                .willRespondWith()
                .status(HttpStatus.BAD_REQUEST.value())
                .body(newJsonBody((body) -> body.stringType("name", "Name is required")
                                .stringType("type", "The value must be strictly 'promotion'"))
                        .build())
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "securityCheckSuccess")
    void checkSecurityShouldReturnCreatedWhenValidRequest() {
        // Given
        var securityRequestDto = SecurityTestData.SECURITY_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var securityResponse = SecurityTestData.SECURITY_RESPONSE_DTO;

        // When
        var result = securityClient.check(securityRequestDto);

        // Then
        assertThat(result).isEqualTo(securityResponse);
    }

    @Test
    @PactTestFor(pactMethod = "securityCheckFailed")
    void checkSecurityShouldReturnNotCreatedWhenValidRequest() {
        // Given
        var securityRequestDto = SecurityTestData.SECURITY_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var securityResponseNotCreated = SecurityTestData.SECURITY_RESPONSE_NOT_CREATED_DTO;

        // When
        var result = securityClient.check(securityRequestDto);

        // Then
        assertThat(result).isEqualTo(securityResponseNotCreated);
    }

    @Test
    @PactTestFor(pactMethod = "securityCheckBadRequest")
    void checkSecurityShouldTrowExceptionWhenInvalidRequest() {
        // Given
        var invalidSecurityRequestDto = SecurityTestData.SECURITY_REQUEST_INVALID_DTO;

        // When & Then
        assertThatThrownBy(() -> securityClient.check(invalidSecurityRequestDto))
                .isInstanceOf(SecurityCheckException.class);
    }
}
