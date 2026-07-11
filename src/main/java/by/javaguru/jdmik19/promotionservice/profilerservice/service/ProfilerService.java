package by.javaguru.jdmik19.promotionservice.profilerservice.service;

import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerRequestDto;
import by.javaguru.jdmik19.promotionservice.profilerservice.dto.ProfilerResponseDto;

public interface ProfilerService {
    ProfilerResponseDto updateCv(ProfilerRequestDto profilerRequestDto);
}
