package by.javaguru.jdmik18.promotionservice.securityservice.dto;

import lombok.Builder;

@Builder
public record SecurityResponse(Long id, Long requestId, boolean passed) {}
