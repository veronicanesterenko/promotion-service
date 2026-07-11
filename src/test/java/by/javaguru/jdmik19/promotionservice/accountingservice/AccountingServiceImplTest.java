package by.javaguru.jdmik19.promotionservice.accountingservice;

import static org.mockito.Mockito.*;

import by.javaguru.jdmik19.promotionservice.accountingservice.service.AccountingServiceImpl;
import by.javaguru.jdmik19.promotionservice.util.AccountingTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AccountingServiceImplTest {

    @Mock
    AccountingClient accountingClient;

    @InjectMocks
    AccountingServiceImpl accountingService;

    @Test
    void allocateBudgetShouldCallAccountingClient() {
        var accountingRequestDto = AccountingTestData.getAccountingRequestDto();
        var accountingResponseDto = AccountingTestData.getAccountingResponseDto();

        when(accountingClient.allocateBudget(accountingRequestDto)).thenReturn(accountingResponseDto);

        // when
        accountingService.allocateBudget(accountingRequestDto);

        // then
        verify(accountingClient, times(1)).allocateBudget(accountingRequestDto);
    }
}
