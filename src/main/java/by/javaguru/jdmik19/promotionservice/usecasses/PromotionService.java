package by.javaguru.jdmik19.promotionservice.usecasses;

import by.javaguru.jdmik19.promotionservice.usecasses.dto.PromotionRequestDto;
import by.javaguru.jdmik19.promotionservice.usecasses.dto.PromotionResponseDto;
import by.javaguru.jdmik19.promotionservice.usecasses.dto.StatusUpdateRequestDto;

public interface PromotionService {
    PromotionResponseDto create(PromotionRequestDto requestDto);

    PromotionResponseDto get(Long id);

    PromotionResponseDto updateStatus(Long requestId, StatusUpdateRequestDto statusUpdateRequestDto);
}
