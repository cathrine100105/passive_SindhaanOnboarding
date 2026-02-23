package com.sindhaan.onboarding.controller;

import com.sindhaan.onboarding.api.OnboardApi;
import com.sindhaan.onboarding.model.OnboardDTO;
import com.sindhaan.onboarding.service.OnboardingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OnboardingController implements OnboardApi {
    private final OnboardingService onboardingService;
    @Override
    public ResponseEntity<List<OnboardDTO>> onboardGet() {
        return ResponseEntity.ok(onboardingService.getAllEmployee());
    }

    @Override
    public ResponseEntity<OnboardDTO> onboardId(@RequestBody OnboardDTO onboardDTO) {
        return ResponseEntity.ok(onboardingService.createOnboard(onboardDTO));
    }
}
