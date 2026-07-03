package by.javaguru.jdmik18.promotionservice.api.controllers;

import by.javaguru.jdmik18.promotionservice.usecasses.PromotionService;
import by.javaguru.jdmik18.promotionservice.usecasses.dto.PromotionRequestDto;
import by.javaguru.jdmik18.promotionservice.usecasses.dto.PromotionResponseDto;
import by.javaguru.jdmik18.promotionservice.usecasses.dto.StatusUpdateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Promotion controller", description = "API for working with promotion requests")
@RequiredArgsConstructor
@RequestMapping("/api/v1/promotion/request")
@Slf4j
@Validated
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    @Operation(summary = "Create Promotion Request")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "201", description = "Request created successfully"),
                @ApiResponse(responseCode = "400", description = "Invalid input data")
            })
    public ResponseEntity<PromotionResponseDto> createPromotionRequest(
            @RequestBody @Valid PromotionRequestDto promotionRequestDto) {
        log.info("Input data for creating promotion request: {}", promotionRequestDto);
        var createdPromotion = promotionService.create(promotionRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdPromotion);
    }

    @GetMapping("/{requestId}")
    @Operation(summary = "Get promotion request", description = "Get by Id")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Promotion request found"),
                @ApiResponse(responseCode = "404", description = "Promotion request not found")
            })
    public ResponseEntity<PromotionResponseDto> getPromotion(@PathVariable Long requestId) {
        log.info(" Promotion requestId: {}", requestId);
        var promotion = promotionService.get(requestId);
        log.info("Getting promotion from database: {}", promotion);

        return ResponseEntity.status(HttpStatus.OK).body(promotion);
    }

    @PatchMapping("/{requestId}")
    @Operation(summary = "Update status of promotion request", description = "Update status by id")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Status updated successfully"),
                @ApiResponse(responseCode = "400", description = "Invalid status"),
                @ApiResponse(responseCode = "404", description = "Promotion request not found")
            })
    public ResponseEntity<PromotionResponseDto> updatePromotionStatus(
            @PathVariable Long requestId, @RequestBody @Valid StatusUpdateRequestDto statusUpdateRequestDto) {
        log.info("New status will be assigned for promotion request with id {}", requestId);
        var promotion = promotionService.updateStatus(requestId, statusUpdateRequestDto);
        log.info("New promotion status is {}", promotion.status());

        return ResponseEntity.status(HttpStatus.OK).body(promotion);
    }
}
