package by.javaguru.jdmik18.promotionservice.usecasses.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Builder;

@Builder
public record PromotionRequestDto(
        @NotBlank(message = "Name is required") String name,

        @NotBlank(message = "Surname is required") String surname,

        @NotNull(message = "cvUuid is required") UUID cvUuid,

        @NotNull(message = "position is required") Long positionId,

        @DecimalMin(value = "0.0", inclusive = false, message = "Budget must be greater than 0") BigDecimal budget) {}
