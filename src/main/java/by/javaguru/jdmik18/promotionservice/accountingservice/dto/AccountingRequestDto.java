package by.javaguru.jdmik18.promotionservice.accountingservice.dto;

import java.math.BigDecimal;
import lombok.Builder;

@Builder(toBuilder = true)
public record AccountingRequestDto(Long requestId, String type, BigDecimal budget) {}
