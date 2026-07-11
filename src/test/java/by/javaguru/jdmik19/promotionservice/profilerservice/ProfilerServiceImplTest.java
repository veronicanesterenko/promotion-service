package by.javaguru.jdmik19.promotionservice.profilerservice;

import by.javaguru.jdmik19.promotionservice.profilerservice.service.ProfilerServiceImpl;
import by.javaguru.jdmik19.promotionservice.util.ProfilerTestData;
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
public class ProfilerServiceImplTest {

    @Mock
    ProfilerClient profilerClient;

    @InjectMocks
    ProfilerServiceImpl profilerService;

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(profilerClient);
    }

    @Test
    void updateCvShouldCallProfilerClient() {
        // given
        var profilerRequestDto = ProfilerTestData.PROFILER_REQUEST_DTO;
        var profilerResponseDto = ProfilerTestData.PROFILER_RESPONSE_DTO;

        when(profilerClient.updateCv(profilerRequestDto)).thenReturn(profilerResponseDto);

        // when
        profilerService.updateCv(profilerRequestDto);

        // then
        verify(profilerClient, times(1)).updateCv(profilerRequestDto);
    }
}
