package by.javaguru.jdmik19.promotionservice.accountingservice;

import by.javaguru.jdmik19.promotionservice.accountingservice.service.AccountingServiceImpl;
import by.javaguru.jdmik19.promotionservice.util.AccountingTestData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountingServiceImplTest {

    @Mock
    AccountingClient accountingClient;

    @InjectMocks
    AccountingServiceImpl accountingService;

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(accountingClient);
    }

    @Test
    void allocateBudgetShouldCallAccountingClient() {
        // given
        var accountingRequestDto = AccountingTestData.ACCOUNTING_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var accountingResponseDto = AccountingTestData.ACCOUNTING_RESPONSE_DTO;

        when(accountingClient.allocateBudget(accountingRequestDto)).thenReturn(accountingResponseDto);

        // when
        accountingService.allocateBudget(accountingRequestDto);

        // then
        verify(accountingClient, times(1)).allocateBudget(accountingRequestDto);
    }
}
