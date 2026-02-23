package com.sindhaan.onboarding.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "onboard")
public class OnboardingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int onboardId;

    private String employeeName;
    private String qualifications;
    private String skills;
    private int phoneNumber;
    private String interviewerName;
    private boolean status;
}
