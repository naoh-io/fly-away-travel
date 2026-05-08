package org.example.Vuelo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class VueloController {
    private static final List<Vuelo> vuelosEnMemoria = new ArrayList<>();
    private static long contadorId = 1;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody NewFlightRequestDTO newFlight) {
        boolean existe = vuelosEnMemoria.stream()
                .anyMatch(v -> v.getFlightNumber().equalsIgnoreCase(newFlight.getFlightNumber()));
        if (existe) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", "El número de vuelo ya existe"));
        }
        if (newFlight.getEstDepartureTime().after(newFlight.getEstArrivalTime())) {
            return ResponseEntity.badRequest().build();
        }
        Vuelo nuevoVuelo = new Vuelo();
        nuevoVuelo.setId(contadorId++);
        nuevoVuelo.setFlightNumber(newFlight.getFlightNumber());
        nuevoVuelo.setAirlineName(newFlight.getAirlineName());
        nuevoVuelo.setEstDepartureTime(newFlight.getEstDepartureTime());
        nuevoVuelo.setEstArrivalTime(newFlight.getEstArrivalTime());
        nuevoVuelo.setAvailableSeats(newFlight.getAvailableSeats());
        vuelosEnMemoria.add(nuevoVuelo);
        Vuelo vueloGuardado = nuevoVuelo;
        return ResponseEntity.ok(new NewIdDTO(nuevoVuelo.getId()));

    }
}
