package by.javaguru.jdmik19.promotionservice.profilerservice;

import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerRequestDto;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerResponseDto;

public interface ProfilerClient {
    ProfilerResponseDto updateCv(ProfilerRequestDto profilerRequestDto);
}
