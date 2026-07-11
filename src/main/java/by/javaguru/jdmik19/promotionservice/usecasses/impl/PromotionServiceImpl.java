package by.javaguru.jdmik19.promotionservice.usecasses.impl;

import by.javaguru.jdmik19.promotionservice.accountingservice.service.AccountingService;
import by.javaguru.jdmik19.promotionservice.api.exception.PromotionRequestNotFoundException;
import by.javaguru.jdmik19.promotionservice.persistence.model.PromotionStatus;
import by.javaguru.jdmik19.promotionservice.persistence.repository.PromotionRepository;
import by.javaguru.jdmik19.promotionservice.securityservice.service.SecurityService;
import by.javaguru.jdmik19.promotionservice.usecasses.PromotionService;
import by.javaguru.jdmik19.promotionservice.usecasses.dto.PromotionRequestDto;
import by.javaguru.jdmik19.promotionservice.usecasses.dto.PromotionResponseDto;
import by.javaguru.jdmik19.promotionservice.usecasses.dto.StatusUpdateRequestDto;
import by.javaguru.jdmik19.promotionservice.usecasses.mapper.PromotionRequestMapper;
import by.javaguru.jdmik19.promotionservice.usecasses.mapper.PromotionRequestDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {
    private final PromotionRepository promotionRepository;
    private final PromotionRequestMapper promotionRequestMapper;
    private final PromotionRequestDtoMapper promotionRequestDtoMapper;
    private final AccountingService accountingService;
    private final SecurityService securityService;

    @Transactional(readOnly = true)
    @Override
    public PromotionResponseDto get(Long id) {
        log.info("Getting promotion with id {}", id);

        return promotionRepository
                .findById(id)
                .map(promotionRequestMapper::mapToDto)
                .orElseThrow(() -> new PromotionRequestNotFoundException("Promotion request not found"));
    }

    @Override
    @Transactional
    public PromotionResponseDto updateStatus(Long requestId, StatusUpdateRequestDto statusUpdate) {
        var promotionRequest = promotionRepository
                .findById(requestId)
                .orElseThrow(() -> new PromotionRequestNotFoundException("Promotion request not found"));
        log.info("Status of promotion request with id {} will be update to {}", requestId, statusUpdate.status());

        promotionRequest.setStatus(statusUpdate.status());
        var updatedPromotion = promotionRepository.save(promotionRequest);
        log.info("Status of promotion with id {} was changed", requestId);

        return promotionRequestMapper.mapToDto(updatedPromotion);
    }

    @Override
    public PromotionResponseDto create(PromotionRequestDto promotionRequestDto) {
        var createdPromotion = promotionRepository.saveAndFlush(promotionRequestDtoMapper.mapToEntity(promotionRequestDto));
        log.info("STATUS OF CREATED PROMOTION IS {}", createdPromotion);


        var accountingResponse =
                accountingService.allocateBudget(promotionRequestMapper.mapToAccountingRequestDto(createdPromotion));
        log.info("Allocating budget status is: {}", accountingResponse.allocated());

        if (!accountingResponse.allocated()) {
            createdPromotion.setStatus(PromotionStatus.BUDGET_FAILED);
            promotionRepository.save(createdPromotion);
            return promotionRequestMapper.mapToDto(createdPromotion);
        }

        var securityResponse = securityService.checkSecurity(promotionRequestMapper.mapToSecurityRequestDto(createdPromotion));
        log.info("Checking security status is: {}", securityResponse.passed());

        if (!securityResponse.passed()) {
            createdPromotion.setStatus(PromotionStatus.SECURITY_FAILED);
            promotionRepository.save(createdPromotion);
            return promotionRequestMapper.mapToDto(createdPromotion);
        }

        createdPromotion.setStatus(PromotionStatus.SECURITY_PASSED);
        promotionRepository.save(createdPromotion);
        return promotionRequestMapper.mapToDto(createdPromotion);
    }
}
