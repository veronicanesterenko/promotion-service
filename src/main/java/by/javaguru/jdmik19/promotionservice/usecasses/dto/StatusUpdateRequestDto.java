package by.javaguru.jdmik19.promotionservice.usecasses.dto;

import by.javaguru.jdmik19.promotionservice.persistence.model.PromotionStatus;
import lombok.Builder;

@Builder
public record StatusUpdateRequestDto(PromotionStatus status) {}
