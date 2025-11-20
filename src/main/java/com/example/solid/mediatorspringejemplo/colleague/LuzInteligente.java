package com.example.solid.mediatorspringejemplo.colleague;

import org.springframework.stereotype.Component;

@Component
public class LuzInteligente {
    public void encender(String ubicacion) {
        System.out.println("LUZ: Encendiendo luces en " + ubicacion);
    }
}