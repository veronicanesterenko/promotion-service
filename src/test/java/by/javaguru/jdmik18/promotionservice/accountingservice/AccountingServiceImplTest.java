package by.javaguru.jdmik18.promotionservice.accountingservice;

import by.javaguru.jdmik18.promotionservice.accountingservice.service.AccountingServiceImpl;
import by.javaguru.jdmik18.promotionservice.util.AccountingTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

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

        //when
        accountingService.allocateBudget(accountingRequestDto);

        //then
        verify(accountingClient, times(1)).allocateBudget(accountingRequestDto);
    }
}
