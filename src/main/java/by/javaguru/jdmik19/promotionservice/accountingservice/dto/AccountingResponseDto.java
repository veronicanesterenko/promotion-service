package by.javaguru.jdmik19.promotionservice.accountingservice.dto;

import lombok.Builder;

@Builder(toBuilder = true)
public record AccountingResponseDto(Long id, Long requestId, boolean allocated) {}
