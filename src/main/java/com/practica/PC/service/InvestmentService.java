package com.practica.PC.service;

import com.practica.PC.model.*;
import com.practica.PC.repository.FunRepository;
import com.practica.PC.repository.InvestmentRepository;
import com.practica.PC.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvestmentService {
    @Autowired
    private InvestmentRepository investmentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FunRepository funRepository;

    public Investment createInvestment(UUID userId, UUID fundId, BigDecimal amountInvested){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new  RuntimeException("Usuario no encontrado"));

        Fund fund = funRepository.findById(fundId)
                .orElseThrow(() -> new RuntimeException("Fondo no encontrado"));

        if (!isCompatible(user.getRiskProfile(), fund.getRisk())){
            throw new RuntimeException("El perfil de riesgo del usuario no es compatible con el fondo");
        }

        if(amountInvested.compareTo(user.getAvailableAmount())>0){
            throw new RuntimeException("Monto invertido excede el monto disponible del usuario");
        }

        //descontar monto disponible
        user.setAvailableAmount(user.getAvailableAmount().subtract(amountInvested));
        userRepository.save(user);

        //Calcular rentabilidad proyectada
        BigDecimal profitability = amountInvested.multiply(
                fund.getEstimatedAnnualProfitability().divide(BigDecimal.valueOf(100))
        );

        Investment investment = new Investment();
        investment.setUser(user);
        investment.setFund(fund);
        investment.setAmountInvested(amountInvested);
        investment.setInvestmentDate(LocalDate.now());
        investment.setProjectedProfitability(profitability);

        return investmentRepository.save(investment);
    }

    public Optional<Investment> getInvestment(UUID inversionId) {
        return investmentRepository.findById(inversionId);
    }

    private boolean isCompatible(RiskProfile profile, Risk risk){
        switch (profile){
            case CONSERVATIVE :
                return risk == Risk.LOW;
            case MODERATE:
                return risk == Risk.LOW || risk == Risk.HALF;
            case AGGRESSIVE:
                return true;
            default:
                return false;
        }
    }
}
