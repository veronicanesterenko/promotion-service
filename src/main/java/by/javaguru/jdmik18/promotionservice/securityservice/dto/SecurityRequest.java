package by.javaguru.jdmik18.promotionservice.securityservice.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record SecurityRequest(Long requestId, String type, String name, String surname, UUID cvUuid) {}
