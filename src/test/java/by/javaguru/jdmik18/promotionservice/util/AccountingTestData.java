package by.javaguru.jdmik18.promotionservice.util;

import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingResponseDto;
import java.math.BigDecimal;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class AccountingTestData {

    public static AccountingRequestDto getAccountingRequestDto() {
        return new AccountingRequestDto(1L, "promotion", BigDecimal.valueOf(10000));
    }

    public static AccountingResponseDto getAccountingResponseDto() {
        return new AccountingResponseDto(
                1L, // id
                1L, // requestId
                true // allocated
                );
    }
}
