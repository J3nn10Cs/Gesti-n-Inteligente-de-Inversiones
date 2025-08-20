package com.practica.PC.repository;

import com.practica.PC.model.Fund;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface FunRepository extends CrudRepository<Fund, UUID> {
}
