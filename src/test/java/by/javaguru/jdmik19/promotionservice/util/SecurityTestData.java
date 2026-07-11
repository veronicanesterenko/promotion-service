package by.javaguru.jdmik19.promotionservice.util;

import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityRequestDto;
import by.javaguru.jdmik19.promotionservice.securityservice.dto.SecurityResponseDto;
import lombok.experimental.UtilityClass;

import java.util.UUID;

@UtilityClass
public final class SecurityTestData {
    public static SecurityRequestDto SECURITY_REQUEST_DTO_WITH_PROMOTION_TYPE = SecurityRequestDto.builder()
            .requestId(1L)
            .type("promotion")
            .name("John")
            .surname("Doe")
            .cvUuid(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
            .build();

    public static SecurityResponseDto SECURITY_RESPONSE_DTO =
            SecurityResponseDto.builder().id(1L).requestId(1L).passed(true).build();

    public static SecurityRequestDto SECURITY_REQUEST_INVALID_DTO = SecurityRequestDto.builder()
            .requestId(1L)
            .type("kh")
            .name("")
            .surname("Doe")
            .cvUuid(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
            .build();

    public static SecurityResponseDto SECURITY_RESPONSE_NOT_CREATED_DTO =
            SecurityResponseDto.builder().passed(false).build();
}
