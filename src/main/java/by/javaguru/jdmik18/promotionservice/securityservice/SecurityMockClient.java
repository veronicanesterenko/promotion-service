package by.javaguru.jdmik18.promotionservice.securityservice;

import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityRequest;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityResponse;
import java.util.random.RandomGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SecurityMockClient implements SecurityClient {

    private final RandomGenerator random = RandomGenerator.getDefault();

    @Override
    public SecurityResponse check(SecurityRequest securityRequest) {
        log.info(
                "SecurityClientMock: Security check for promotion requestId: {}, name: {}, surname: {}",
                securityRequest.requestId(),
                securityRequest.name(),
                securityRequest.surname());
        return SecurityResponse.builder()
                .id(random.nextLong())
                .requestId(securityRequest.requestId())
                .passed(true)
                .build();
    }
}
