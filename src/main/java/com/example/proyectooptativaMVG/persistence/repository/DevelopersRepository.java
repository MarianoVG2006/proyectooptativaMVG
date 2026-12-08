package com.example.proyectooptativaMVG.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectooptativaMVG.persistence.model.Developers;

public interface  DevelopersRepository extends JpaRepository<Developers, Long> {
    
}
