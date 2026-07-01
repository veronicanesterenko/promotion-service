package by.javaguru.jdmik18.promotionservice.securityservice.service;

import by.javaguru.jdmik18.promotionservice.securityservice.SecurityClient;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityRequest;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

    private final SecurityClient securityClient;

    @Override
    public SecurityResponse checkSecurity(SecurityRequest securityRequest) {
        try {
            var securityResponse = securityClient.check(securityRequest);
            log.info("Security check status: {}", securityResponse.passed());
            return securityResponse;
        } catch (Exception e) {
            return createFallback(securityRequest, e);
        }
    }

    private SecurityResponse createFallback(SecurityRequest securityRequest, Exception e) {
        log.warn("Error checking security for: {}, {}", securityRequest.type(), e.getMessage());
        return SecurityResponse.builder().passed(false).build();
    }
}
