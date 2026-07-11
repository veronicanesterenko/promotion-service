package by.javaguru.jdmik19.promotionservice.securityservice.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record SecurityRequestDto(Long requestId, String type, String name, String surname, UUID cvUuid) {}
