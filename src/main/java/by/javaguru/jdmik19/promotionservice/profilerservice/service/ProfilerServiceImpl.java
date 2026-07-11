package by.javaguru.jdmik19.promotionservice.profilerservice.service;

import by.javaguru.jdmik19.promotionservice.profilerservice.ProfilerClient;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerRequestDto;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProfilerServiceImpl implements ProfilerService {

    private final ProfilerClient profilerClient;

    @Override
    public ProfilerResponseDto updateCv(ProfilerRequestDto profilerRequestDto) {
        try {
            var profilerResponseDto = profilerClient.updateCv(profilerRequestDto);
            log.info("Start update for cv with uuid {}", profilerRequestDto.cvUuid());
            return profilerResponseDto;
        } catch (Exception e) {
            return createFallback(profilerRequestDto, e);
        }
    }

    private ProfilerResponseDto createFallback(ProfilerRequestDto profilerRequestDto, Exception e) {
        log.info("Error updating cv for uuid {}, {}", profilerRequestDto.cvUuid(), e.getMessage());
        return ProfilerResponseDto.builder().updated(false).build();
    }
}
