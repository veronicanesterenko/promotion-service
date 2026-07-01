package by.javaguru.jdmik18.promotionservice.accountingservice.service;

import by.javaguru.jdmik18.promotionservice.accountingservice.AccountingClient;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountingServiceImpl implements AccountingService {

    private final AccountingClient accountingClient;

    @Override
    public AccountingResponseDto allocateBudget(AccountingRequestDto accountingRequestDto) {
        try {
            var accountingResponse = accountingClient.allocateBudget(accountingRequestDto);
            log.info("Allocating budget status: {}", accountingResponse.allocated());
            return accountingResponse;
        } catch (Exception e) {
            return createFallback(accountingRequestDto, e);
        }
    }

    private AccountingResponseDto createFallback(AccountingRequestDto accountingRequestDto, Exception e) {
        log.warn("Error allocating budget for: {}, {}", accountingRequestDto.type(), e.getMessage());
        return AccountingResponseDto.builder().allocated(false).build();
    }
}
