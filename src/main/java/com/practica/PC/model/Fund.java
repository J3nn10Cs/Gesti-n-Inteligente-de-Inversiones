package com.practica.PC.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class Fund {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)")
    private UUID foundId;
    private String foundName;
    private  Risk risk;
    private BigDecimal estimatedAnnualProfitability;

    public Fund() {
    }

    public Fund(UUID foundId, String foundName, Risk risk, BigDecimal estimatedAnnualProfitability) {
        this.foundId = foundId;
        this.foundName = foundName;
        this.risk = risk;
        this.estimatedAnnualProfitability = estimatedAnnualProfitability;
    }

    public UUID getFoundId() {
        return foundId;
    }

    public String getFoundName() {
        return foundName;
    }

    public Risk getRisk() {
        return risk;
    }

    public BigDecimal getEstimatedAnnualProfitability() {
        return estimatedAnnualProfitability;
    }

    public void setFoundId(UUID foundId) {
        this.foundId = foundId;
    }

    public void setFoundName(String foundName) {
        this.foundName = foundName;
    }

    public void setRisk(Risk risk) {
        this.risk = risk;
    }

    public void setEstimatedAnnualProfitability(BigDecimal estimatedAnnualProfitability) {
        this.estimatedAnnualProfitability = estimatedAnnualProfitability;
    }
}

