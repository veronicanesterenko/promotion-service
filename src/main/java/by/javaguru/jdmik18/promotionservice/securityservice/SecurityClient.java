package by.javaguru.jdmik18.promotionservice.securityservice;

import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityRequest;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityResponse;

public interface SecurityClient {
    SecurityResponse check(SecurityRequest securityRequest);
}
