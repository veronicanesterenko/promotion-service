package by.javaguru.jdmik18.promotionservice.accountingservice.dto;

import lombok.Builder;

@Builder
public record AccountingResponseDto(Long id, Long requestId, boolean allocated) {}
