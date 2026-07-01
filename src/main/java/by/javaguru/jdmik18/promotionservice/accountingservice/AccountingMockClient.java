package by.javaguru.jdmik18.promotionservice.accountingservice;

import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingResponseDto;
import java.util.random.RandomGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AccountingMockClient implements AccountingClient {
    private final RandomGenerator random = RandomGenerator.getDefault();

    @Override
    public AccountingResponseDto allocateBudget(AccountingRequestDto accountingRequestDto) {
        log.info(
                "Allocating budget for requestId: {}, budget: {}",
                accountingRequestDto.requestId(),
                accountingRequestDto.budget());

        return AccountingResponseDto.builder()
                .id(random.nextLong())
                .requestId(accountingRequestDto.requestId())
                .allocated(true)
                .build();
    }
}
