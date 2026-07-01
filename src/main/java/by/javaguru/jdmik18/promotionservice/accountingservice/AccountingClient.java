package by.javaguru.jdmik18.promotionservice.accountingservice;

import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingResponseDto;

public interface AccountingClient {
    AccountingResponseDto allocateBudget(AccountingRequestDto requestDto);
}
