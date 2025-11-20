package com.example.solid.mediatorspringejemplo.event;

import org.springframework.context.ApplicationEvent;

public class MovimientoDetectadoEvent extends ApplicationEvent {
    private String ubicacion;

    public MovimientoDetectadoEvent(Object source, String ubicacion) {
        super(source);
        this.ubicacion = ubicacion;
    }

    public String getUbicacion() {
        return ubicacion;
    }
}