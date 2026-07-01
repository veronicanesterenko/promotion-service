package by.javaguru.jdmik18.promotionservice.accountingservice.service;

import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingResponseDto;

public interface AccountingService {
    AccountingResponseDto allocateBudget(AccountingRequestDto request);
}
