package com.example.solid.mediatorspringejemplo.colleague;

import com.example.solid.mediatorspringejemplo.event.MovimientoDetectadoEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SensorMovimiento {

    private final ApplicationEventPublisher eventPublisher; // El Mediador genérico de Spring

    public SensorMovimiento(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void detectar(String ubicacion) {
        System.out.println("SENSOR: Movimiento detectado en " + ubicacion);
        // Publica el evento al sistema (Mediador)
        MovimientoDetectadoEvent evento = new MovimientoDetectadoEvent(this, ubicacion);
        eventPublisher.publishEvent(evento);
    }
}