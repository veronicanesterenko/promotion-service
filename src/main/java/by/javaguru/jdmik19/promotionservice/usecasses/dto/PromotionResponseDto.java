package by.javaguru.jdmik19.promotionservice.usecasses.dto;

import by.javaguru.jdmik19.promotionservice.persistence.model.PromotionStatus;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Builder;

@Builder
public record PromotionResponseDto(Long id, UUID cvUuid, Long positionId, BigDecimal budget, PromotionStatus status) {}
