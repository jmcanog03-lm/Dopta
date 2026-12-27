package com.josema.proyectofinal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller 

@RequestMapping ("/inicio")

public class InicioSesionController {
    

    @GetMapping("")
    public String getInicioSesion() {
        return "iniciosesion";
    }
    
    
    @GetMapping("registro")
    public String getFormRegistro() {
        return "registro";
    }
    






}
