package by.javaguru.jdmik19.promotionservice.securityservice;

import by.javaguru.jdmik19.promotionservice.api.exception.SecurityCheckException;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Primary
@Slf4j
@Component
@RequiredArgsConstructor
public class SecurityRestClient implements SecurityClient {

    private final RestTemplate restTemplate;

    public static final String SECURITY_SERVICE_URL = "/api/v1/security/check";

    @Value("${remote.security-service.base-url}")
    private String securityServiceBaseUrl;

    @Override
    public SecurityResponseDto check(SecurityRequestDto securityRequestDto) {
        try {
            var securityResponseDtoResponseEntity = restTemplate.postForEntity(
                    securityServiceBaseUrl + SECURITY_SERVICE_URL, securityRequestDto, SecurityResponseDto.class);
            return securityResponseDtoResponseEntity.getBody();
        } catch (RestClientException e) {
            throw new SecurityCheckException("Security check failed", e);
        }
    }
}
