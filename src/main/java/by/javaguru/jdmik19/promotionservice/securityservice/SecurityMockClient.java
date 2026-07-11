package by.javaguru.jdmik19.promotionservice.securityservice;

import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;
import java.util.random.RandomGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SecurityMockClient implements SecurityClient {

    private final RandomGenerator random = RandomGenerator.getDefault();

    @Override
    public SecurityResponseDto check(SecurityRequestDto securityRequestDto) {
        log.info(
                "SecurityClientMock: Security check for promotion requestId: {}, name: {}, surname: {}",
                securityRequestDto.requestId(),
                securityRequestDto.name(),
                securityRequestDto.surname());
        return SecurityResponseDto.builder()
                .id(random.nextLong())
                .requestId(securityRequestDto.requestId())
                .passed(true)
                .build();
    }
}
