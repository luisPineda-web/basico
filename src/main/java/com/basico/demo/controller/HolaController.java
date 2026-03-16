/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.basico.demo.controller;

/**
 *
 * @author luis
 */
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping("/hola")
    public String holaMundo() {
        return "¡Hola desde Spring Boot!";
    }
    
    @GetMapping("/")
    public String inicio() {
        return "Microservicio funcionando correctamente";
    }
}
