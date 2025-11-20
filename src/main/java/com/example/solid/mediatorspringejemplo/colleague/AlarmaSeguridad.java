package com.example.solid.mediatorspringejemplo.colleague;

import org.springframework.stereotype.Component;

@Component
public class AlarmaSeguridad {
    public void activar() {
        System.out.println("ALARMA: ¡Sonando alarma de seguridad!");
    }
}