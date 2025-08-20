package com.practica.PC.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Investment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)")
    private UUID investment;

    @ManyToOne
    private User user;

    @ManyToOne
    private Fund fund;

    private BigDecimal amountInvested;
    private LocalDate investmentDate;
    private BigDecimal projectedProfitability;

    public UUID getInvestment() {
        return investment;
    }

    public User getUser() {
        return user;
    }

    public Fund getFund() {
        return fund;
    }

    public BigDecimal getAmountInvested() {
        return amountInvested;
    }

    public LocalDate getInvestmentDate() {
        return investmentDate;
    }

    public BigDecimal getProjectedProfitability() {
        return projectedProfitability;
    }

    public void setInvestment(UUID investment) {
        this.investment = investment;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setFund(Fund fund) {
        this.fund = fund;
    }

    public void setAmountInvested(BigDecimal amountInvested) {
        this.amountInvested = amountInvested;
    }

    public void setInvestmentDate(LocalDate investmentDate) {
        this.investmentDate = investmentDate;
    }

    public void setProjectedProfitability(BigDecimal projectedProfitability) {
        this.projectedProfitability = projectedProfitability;
    }
}
