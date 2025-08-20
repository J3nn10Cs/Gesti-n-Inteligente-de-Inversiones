package com.practica.PC.controller;

import com.practica.PC.model.Fund;
import com.practica.PC.service.FundService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/funds")
public class FundsController {

    FundService funService;

    @PostMapping
    public ResponseEntity<?> createFund(@RequestBody Fund fund){
        try{
            return  ResponseEntity.status(201).body(funService.createFund(fund));
        }catch (RuntimeException e){
            return  ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
