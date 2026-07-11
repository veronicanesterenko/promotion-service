package by.javaguru.jdmik19.promotionservice.util;

import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingResponseDto;
import lombok.experimental.UtilityClass;

import java.math.BigDecimal;

@UtilityClass
public final class AccountingTestData {

    public static AccountingRequestDto ACCOUNTING_REQUEST_DTO_WITH_PROMOTION_TYPE = AccountingRequestDto.builder()
            .requestId(1L)
            .type("promotion")
            .budget(BigDecimal.valueOf(10000))
            .build();

    public static AccountingResponseDto ACCOUNTING_RESPONSE_DTO =
            AccountingResponseDto.builder().id(1L).requestId(1L).allocated(true).build();

    public static AccountingRequestDto ACCOUNTING_REQUEST_INVALID_DTO = AccountingRequestDto.builder()
            .requestId(1L)
            .type("prom")
            .budget(BigDecimal.valueOf(600000))
            .build();

    public static AccountingResponseDto ACCOUNTING_RESPONSE_NOT_CREATED_DTO = AccountingResponseDto.builder()
            .id(null)
            .requestId(null)
            .allocated(false)
            .build();
}
