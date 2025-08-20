package com.practica.PC.repository;

import com.practica.PC.model.Investment;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface InvestmentRepository  extends CrudRepository<Investment, UUID> {
}
