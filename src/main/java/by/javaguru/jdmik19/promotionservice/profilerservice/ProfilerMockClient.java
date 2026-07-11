package by.javaguru.jdmik19.promotionservice.profilerservice;

import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerRequestDto;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.random.RandomGenerator;

@Slf4j
@Component
public class ProfilerMockClient implements ProfilerClient {

    private final RandomGenerator random = RandomGenerator.getDefault();

    @Override
    public ProfilerResponseDto updateCv(ProfilerRequestDto profilerRequestDto) {
        log.info("Update cv for UUID {}", profilerRequestDto.cvUuid());

        return ProfilerResponseDto.builder()
                .id(random.nextLong(1, Long.MAX_VALUE))
                .cvUuid(UUID.randomUUID())
                .positionId(random.nextLong(1, 50))
                .updated(true)
                .build();
    }
}
