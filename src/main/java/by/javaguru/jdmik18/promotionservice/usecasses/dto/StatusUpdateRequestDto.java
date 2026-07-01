package by.javaguru.jdmik18.promotionservice.usecasses.dto;

import by.javaguru.jdmik18.promotionservice.persistence.model.PromotionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record StatusUpdateRequestDto(
        @NotNull(message = "Status is required")
        PromotionStatus status
) {
}
