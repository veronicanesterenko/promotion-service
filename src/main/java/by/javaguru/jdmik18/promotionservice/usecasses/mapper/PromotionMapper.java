package by.javaguru.jdmik18.promotionservice.usecasses.mapper;

import by.javaguru.jdmik18.promotionservice.accountingservice.dto.AccountingRequestDto;
import by.javaguru.jdmik18.promotionservice.persistence.model.PromotionRequest;
import by.javaguru.jdmik18.promotionservice.persistence.model.PromotionStatus;
import by.javaguru.jdmik18.promotionservice.securityservice.dto.SecurityRequest;
import by.javaguru.jdmik18.promotionservice.usecasses.dto.PromotionRequestDto;
import by.javaguru.jdmik18.promotionservice.usecasses.dto.PromotionResponseDto;
import java.util.random.RandomGenerator;
import org.springframework.stereotype.Component;

@Component
public class PromotionMapper {

    private final RandomGenerator random = RandomGenerator.getDefault();

    public PromotionResponseDto toDto(PromotionRequest entity) {
        return PromotionResponseDto.builder()
                .id(entity.getId())
                .cvUuid(entity.getCvUuid())
                .positionId(entity.getPositionId())
                .budget(entity.getBudget())
                .status(entity.getStatus())
                .build();
    }

    public PromotionRequest toEntity(PromotionRequestDto dto) {
        return PromotionRequest.builder()
                .name(dto.name())
                .surname(dto.surname())
                .cvUuid(dto.cvUuid())
                .positionId(dto.positionId())
                .budget(dto.budget())
                .status(PromotionStatus.CREATED)
                .build();
    }

    public AccountingRequestDto toAccountingRequest(PromotionRequestDto promotionRequestDto) {
        return AccountingRequestDto.builder()
                .requestId(random.nextLong())
                .type("promotion")
                .budget(promotionRequestDto.budget())
                .build();
    }

    public SecurityRequest toSecurityRequest(PromotionRequestDto promotionRequestDto) {
        return SecurityRequest.builder()
                .requestId(random.nextLong())
                .type("promotion")
                .name(promotionRequestDto.name())
                .surname(promotionRequestDto.surname())
                .cvUuid(promotionRequestDto.cvUuid())
                .build();
    }
}
