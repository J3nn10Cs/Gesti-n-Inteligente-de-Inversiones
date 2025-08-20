package com.practica.PC.controller;

import com.practica.PC.model.Investment;
import com.practica.PC.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/investments")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @PostMapping
    public ResponseEntity<?> createInvestment(@RequestBody Map<String, Object> body ){
        UUID userId = UUID.fromString(body.get("userId").toString());
        UUID fundId = UUID.fromString(body.get("fundId").toString());
        BigDecimal amount =  new BigDecimal(body.get("amountInvested").toString());

        try {
            Investment investment = investmentService.createInvestment(userId, fundId, amount);
            return ResponseEntity.status(HttpStatus.CREATED).body(investment);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{investmentId}")
    public ResponseEntity<?> getInvestment(@PathVariable UUID investmentId){
        return investmentService.getInvestment(investmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
