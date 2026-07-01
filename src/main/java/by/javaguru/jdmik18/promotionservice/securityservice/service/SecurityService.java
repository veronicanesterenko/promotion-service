package by.javaguru.jdmik18.promotionservice.securityservice.service;

import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityRequest;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityResponse;

public interface SecurityService {
    SecurityResponse checkSecurity(SecurityRequest securityRequest);
}
