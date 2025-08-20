package com.practica.PC.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)")
    private UUID userId;

    private String fullName;
    private RiskProfile riskProfile;
    private BigDecimal availableAmount;

    public User() {
    }

    public User(UUID userId, String fullName, RiskProfile riskProfile, BigDecimal availableAmount) {
        this.userId = userId;
        this.fullName = fullName;
        this.riskProfile = riskProfile;
        this.availableAmount = availableAmount;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public RiskProfile getRiskProfile() {
        return riskProfile;
    }

    public BigDecimal getAvailableAmount() {
        return availableAmount;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setRiskProfile(RiskProfile riskProfile) {
        this.riskProfile = riskProfile;
    }

    public void setAvailableAmount(BigDecimal availableAmount) {
        this.availableAmount = availableAmount;
    }
}

