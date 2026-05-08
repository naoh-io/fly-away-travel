package org.example.Vuelo;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class VueloController {
    public static final List<Vuelo> vuelosEnMemoria = new ArrayList<>();
    private static long contadorId = 1;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody NewFlightRequestDTO newFlight) {
        boolean existe = vuelosEnMemoria.stream()
                .anyMatch(v -> v.getFlightNumber().equalsIgnoreCase(newFlight.getFlightNumber()));
        if (existe) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", "El número de vuelo ya existe"));
        }
        if (newFlight.getEstDepartureTime().isAfter(newFlight.getEstArrivalTime())) {
            return ResponseEntity.badRequest().body("La fecha de salida no puede ser posterior a la de llegada");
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
        return ResponseEntity.status(HttpStatus.CREATED).body(new NewIdDTO(nuevoVuelo.getId()));

    }
    @GetMapping("/search")
    public ResponseEntity<?> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName) {

        var resultados = vuelosEnMemoria.stream()
                .filter(v -> (flightNumber == null || v.getFlightNumber().contains(flightNumber)))
                .filter(v -> (airlineName == null || v.getAirlineName().contains(airlineName)))
                .toList();

        return ResponseEntity.ok(resultados);
    }
    @DeleteMapping("/clear")
    public ResponseEntity<?> clear() {
        vuelosEnMemoria.clear();
        contadorId = 1L;
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create-many")
    public ResponseEntity<?> createMany(@RequestBody CreateManyDTO manyFlights) {
        if (manyFlights == null || manyFlights.getInputs() == null) {
            return ResponseEntity.badRequest().build();
        }

        for (NewFlightRequestDTO input : manyFlights.getInputs()) {
            this.create(input);
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

class CreateManyDTO {
    private List<NewFlightRequestDTO> inputs;

    public CreateManyDTO() {}

    public List<NewFlightRequestDTO> getInputs() { return inputs; }
    public void setInputs(List<NewFlightRequestDTO> inputs) { this.inputs = inputs; }
}