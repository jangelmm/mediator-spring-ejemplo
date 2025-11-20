package com.example.solid.mediatorspringejemplo.mediator;

import com.example.solid.mediatorspringejemplo.colleague.AlarmaSeguridad;
import com.example.solid.mediatorspringejemplo.colleague.LuzInteligente;
import com.example.solid.mediatorspringejemplo.event.MovimientoDetectadoEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SmartHomeMediator {

    private final LuzInteligente luz;
    private final AlarmaSeguridad alarma;

    public SmartHomeMediator(LuzInteligente luz, AlarmaSeguridad alarma) {
        this.luz = luz;
        this.alarma = alarma;
    }

    // @EventListener convierte a este método en el receptor del "notify"
    @EventListener
    public void manejarMovimiento(MovimientoDetectadoEvent event) {
        String ubicacion = event.getUbicacion();
        System.out.println("MEDIADOR: Coordinando respuesta para movimiento en " + ubicacion);

        // Lógica centralizada de coordinación:
        luz.encender(ubicacion); // Siempre enciende la luz

        if ("boveda".equalsIgnoreCase(ubicacion)) {
            alarma.activar(); // Solo activa alarma si es en la bóveda
        }
    }
}