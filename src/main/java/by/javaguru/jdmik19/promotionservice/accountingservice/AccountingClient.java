package by.javaguru.jdmik19.promotionservice.accountingservice;

import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingResponseDto;

public interface AccountingClient {
    AccountingResponseDto allocateBudget(AccountingRequestDto requestDto);
}
