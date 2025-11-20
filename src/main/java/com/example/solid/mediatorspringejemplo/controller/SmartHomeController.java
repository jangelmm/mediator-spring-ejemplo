package com.example.solid.mediatorspringejemplo.controller;

import com.example.solid.mediatorspringejemplo.colleague.SensorMovimiento;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/smarthome")
public class SmartHomeController {

    private final SensorMovimiento sensor;

    public SmartHomeController(SensorMovimiento sensor) {
        this.sensor = sensor;
    }

    @PostMapping("/movimiento")
    public ResponseEntity<String> reportarMovimiento(@RequestParam String ubicacion) {
        // El cliente solo interactúa con el sensor
        sensor.detectar(ubicacion);
        return ResponseEntity.ok("Movimiento reportado en: " + ubicacion);
    }
}