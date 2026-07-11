package by.javaguru.jdmik19.promotionservice.securityservice.service;

import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;

public interface SecurityService {
    SecurityResponseDto checkSecurity(SecurityRequestDto securityRequestDto);
}
