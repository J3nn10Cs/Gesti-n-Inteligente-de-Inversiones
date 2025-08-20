package com.practica.PC.service;

import com.practica.PC.model.Fund;
import com.practica.PC.repository.FunRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FundService {
    @Autowired
    private FunRepository funRepository;

    public Fund createFund(Fund fund){
        return funRepository.save(fund);
    }
}
