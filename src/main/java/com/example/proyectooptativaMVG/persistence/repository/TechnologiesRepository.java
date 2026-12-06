package com.example.proyectooptativaMVG.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectooptativaMVG.persistence.model.Technologies;

public interface TechnologiesRepository extends JpaRepository<Technologies, Long> {
    
}
