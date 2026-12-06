package com.example.proyectooptativaMVG.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectooptativaMVG.persistence.model.Status;

public interface StatusRepository extends JpaRepository<Status, Long> {
    
}