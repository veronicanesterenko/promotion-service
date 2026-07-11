package by.javaguru.jdmik19.promotionservice.profilerservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record ProfilerResponseDto(Long id, UUID cvUuid, Long positionId, boolean updated) {}
