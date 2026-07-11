package by.javaguru.jdmik19.promotionservice.securityservice;

import by.javaguru.jdmik19.promotionservice.securityservice.service.SecurityServiceImpl;
import by.javaguru.jdmik19.promotionservice.util.SecurityTestData;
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
public class SecurityServiceImplTest {

    @Mock
    SecurityClient securityClient;

    @InjectMocks
    SecurityServiceImpl securityService;

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(securityClient);
    }

    @Test
    void checkSecurityShouldCallSecurityClient() {
        // given
        var securityRequestDto = SecurityTestData.SECURITY_REQUEST_DTO_WITH_PROMOTION_TYPE;
        var securityResponseDto = SecurityTestData.SECURITY_RESPONSE_DTO;

        when(securityClient.check(securityRequestDto)).thenReturn(securityResponseDto);

        // when
        securityService.checkSecurity(securityRequestDto);

        // then
        verify(securityClient, times(1)).check(securityRequestDto);
    }
}
