package com.sindhaan.onboarding.service;

import com.sindhaan.onboarding.entity.OnboardingEntity;
import com.sindhaan.onboarding.model.OnboardDTO;
import com.sindhaan.onboarding.repo.OnboardingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OnboardingService {

    private final OnboardingRepository onboardingRepository;
    public OnboardDTO createOnboard(OnboardDTO onboardDTO) {
        OnboardingEntity entity = OnboardingEntity.builder()
                .employeeName(onboardDTO.getEmployeeName())
                .interviewerName(onboardDTO.getInterviewerName())
                .qualifications(onboardDTO.getQualification())
                .phoneNumber(onboardDTO.getPhoneNumber())
                .skills(onboardDTO.getSkills())
                .status(onboardDTO.getStatus())
                .build();
        OnboardingEntity saved = onboardingRepository.save(entity);

        OnboardDTO dto = new OnboardDTO();

        dto.setOnboardId(saved.getOnboardId());
        dto.setEmployeeName(saved.getEmployeeName());
        dto.setInterviewerName(saved.getInterviewerName());
        dto.setSkills(saved.getSkills());
        dto.setQualification(saved.getQualifications());
        dto.setPhoneNumber(saved.getPhoneNumber());
        dto.setStatus(saved.isStatus());

        return dto;

    }

    public List<OnboardDTO> getAllEmployee() {
        List<OnboardingEntity> entity = onboardingRepository.findAll();
        List<OnboardDTO> onboardDTOS = new ArrayList<>();
        for(OnboardingEntity onboardingEntity: entity){
            OnboardDTO dto = new OnboardDTO();

            dto.setOnboardId(onboardingEntity.getOnboardId());
            dto.setEmployeeName(onboardingEntity.getEmployeeName());
            dto.setQualification(onboardingEntity.getQualifications());
            dto.setSkills(onboardingEntity.getSkills());
            dto.setInterviewerName(onboardingEntity.getInterviewerName());
            dto.setStatus(onboardingEntity.isStatus());
            dto.setPhoneNumber(onboardingEntity.getPhoneNumber());

            onboardDTOS.add(dto);
        }
        return onboardDTOS;
    }
}
