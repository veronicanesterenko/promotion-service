package by.javaguru.jdmik19.promotionservice.accountingservice;

import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingResponseDto;
import by.javaguru.jdmik19.promotionservice.api.exception.AllocatingBudgetException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Primary
@Slf4j
@Component
@RequiredArgsConstructor
public class AccountingRestClient implements AccountingClient {

    private final RestTemplate restTemplate;

    public static final String ACCOUNTING_SERVICE_URL = "/api/v1/accounting/allocation";

    @Value(value = "${remote.accounting-service.base-url}")
    private String accountingServiceBaseUrl;

    @Override
    public AccountingResponseDto allocateBudget(AccountingRequestDto requestDto) {

        try {
            var accountingResponseDtoResponseEntity = restTemplate.postForEntity(
                    accountingServiceBaseUrl + ACCOUNTING_SERVICE_URL,
                    requestDto,
                    AccountingResponseDto.class);
            return accountingResponseDtoResponseEntity.getBody();
        } catch (RestClientException exception) {
            throw new AllocatingBudgetException("Allocating budget failed", exception);
        }
    }
}
