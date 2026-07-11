package by.javaguru.jdmik19.promotionservice.securityservice.dto;

import lombok.Builder;

@Builder
public record SecurityResponseDto(Long id, Long requestId, boolean passed) {}
