package by.javaguru.jdmik19.promotionservice.securityservice.service;

import by.javaguru.jdmik19.promotionservice.securityservice.SecurityClient;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

    private final SecurityClient securityClient;

    @Override
    public SecurityResponseDto checkSecurity(SecurityRequestDto securityRequestDto) {
        try {
            var securityResponse = securityClient.check(securityRequestDto);
            log.info("Security check status: {}", securityResponse.passed());
            return securityResponse;
        } catch (Exception e) {
            return createFallback(securityRequestDto, e);
        }
    }

    private SecurityResponseDto createFallback(SecurityRequestDto securityRequestDto, Exception e) {
        log.warn("Error checking security for: {}, {}", securityRequestDto.type(), e.getMessage());
        return SecurityResponseDto.builder().passed(false).build();
    }
}
