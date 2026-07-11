package by.javaguru.jdmik19.promotionservice.accountingservice.service;

import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingResponseDto;

public interface AccountingService {
    AccountingResponseDto allocateBudget(AccountingRequestDto request);
}
