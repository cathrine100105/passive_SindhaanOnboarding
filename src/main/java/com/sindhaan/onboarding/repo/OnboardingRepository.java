package com.sindhaan.onboarding.repo;

import com.sindhaan.onboarding.entity.OnboardingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OnboardingRepository extends JpaRepository<OnboardingEntity,Integer> {
}
