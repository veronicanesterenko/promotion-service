package by.javaguru.jdmik19.promotionservice.util;

import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik19.promotionservice.accountingservice.dto.AccountingResponseDto;
import java.math.BigDecimal;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class AccountingTestData {

    public static AccountingRequestDto getAccountingRequestDto() {
        return new AccountingRequestDto(1L, "promotion", BigDecimal.valueOf(10000));
    }

    public static AccountingResponseDto getAccountingResponseDto() {
        return new AccountingResponseDto(1L, 1L, true);
    }

    public static AccountingResponseDto getAccountingNotCreatedDto() {
        return AccountingResponseDto.builder()
                .id(null)
                .requestId(null)
                .allocated(false)
                .build();
    }

    public static AccountingRequestDto getInvalidAccountingRequestDto() {
        return AccountingRequestDto.builder()
                .requestId(1L)
                .type("promotion")
                .budget(BigDecimal.valueOf(600000))
                .build();
    }
}
