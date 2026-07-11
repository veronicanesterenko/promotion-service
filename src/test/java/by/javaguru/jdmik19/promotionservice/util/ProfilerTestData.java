package by.javaguru.jdmik19.promotionservice.util;

import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerRequestDto;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerResponseDto;
import lombok.experimental.UtilityClass;

import java.util.UUID;

@UtilityClass
public final class ProfilerTestData {

    public static ProfilerRequestDto PROFILER_REQUEST_DTO = ProfilerRequestDto.builder()
            .cvUuid(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
            .positionId(1L)
            .build();

    public static ProfilerResponseDto PROFILER_RESPONSE_DTO = ProfilerResponseDto.builder()
            .id(1L)
            .cvUuid(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
            .positionId(1L)
            .updated(true)
            .build();
}
