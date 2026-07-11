package by.javaguru.jdmik19.promotionservice.securityservice;

import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;

public interface SecurityClient {
    SecurityResponseDto check(SecurityRequestDto securityRequestDto);
}
