package com.example.proyectooptativaMVG.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyectooptativaMVG.controller.converter.StatusConverter;
import com.example.proyectooptativaMVG.service.StatusService;

import lombok.AllArgsConstructor;

@RestController 
@CrossOrigin 
@AllArgsConstructor 
@RequestMapping ("/api/v1/status")
public class StatusController {

    StatusConverter statusconverter;

    StatusService statusservice;

    
    
}