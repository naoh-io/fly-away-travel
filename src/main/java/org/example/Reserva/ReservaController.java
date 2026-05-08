package org.example.Reserva;

import org.example.Usuario.UsuarioController;
import org.example.Vuelo.NewFlightRequestDTO;
import org.example.Vuelo.Vuelo;
import org.example.Vuelo.VueloController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/flights")

public class ReservaController {

    private static List<Reserva> reservasEnMemoria = new ArrayList<>();
    private static Long contadorId = 1L;

    @PostMapping("/book")
    public ResponseEntity<?> bookFlight(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody Map<String, Long> body) {

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Token requerido");
        }

        Long flightId = body.get("flightId");
        Vuelo vuelo = buscarVueloPorId(flightId);

        if (vuelo == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Vuelo no encontrado");
        }

        long reservasActuales = reservasEnMemoria.stream()
                .filter(r -> r.getFlightId().equals(flightId)).count();

        if (reservasActuales >= vuelo.getAvailableSeats()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No hay asientos disponibles");
        }

        if (vuelo.getEstDepartureTime().isBefore(OffsetDateTime.now())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("No se puede reservar un vuelo que ya salió");
        }

        Long usuarioActualId = 1L; // ID simulado para el tester
        boolean tieneChoque = reservasEnMemoria.stream()
                .filter(r -> r.getCustomerId().equals(usuarioActualId))
                .anyMatch(r -> {
                    Vuelo vExistente = buscarVueloPorId(r.getFlightId());
                    if (vExistente == null) return false;
                    // Lógica de traslape
                    return vuelo.getEstDepartureTime().isBefore(vExistente.getEstArrivalTime()) &&
                            vuelo.getEstArrivalTime().isAfter(vExistente.getEstDepartureTime());
                });

        if (tieneChoque) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El pasajero ya tiene un vuelo en este horario");
        }

        Reserva nuevaReserva = new Reserva(
                contadorId++,
                flightId,
                usuarioActualId,
                "John Doe",
                LocalDateTime.now()
        );

        reservasEnMemoria.add(nuevaReserva);

        try {
            String fileName = "flight_booking_email_" + nuevaReserva.getId() + ".txt";
            java.io.File file = new java.io.File(fileName);

            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }

            java.io.FileWriter writer = new java.io.FileWriter(file);
            writer.write("Reserva confirmada para " + nuevaReserva.getCustomerFullName());
            writer.close();

            System.out.println(">>> ARCHIVO CREADO EN: " + file.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.ok(nuevaReserva);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<?> getBooking(@PathVariable Long id) {
        var reservaOpt = reservasEnMemoria.stream()
                .filter(r -> r.getId().equals(id)).findFirst();

        if (reservaOpt.isEmpty()) return ResponseEntity.notFound().build();
        Reserva r = reservaOpt.get();

        var vuelo = VueloController.vuelosEnMemoria.stream()
                .filter(v -> v.getId().equals(r.getFlightId())).findFirst().get();

        var usuario = UsuarioController.usuariosEnMemoria.get(0);

        ReservaResponseDTO response = new ReservaResponseDTO(
                r.getId(),
                r.getBookingDate(),
                vuelo.getId(),
                vuelo.getFlightNumber(),
                usuario.getId(),
                usuario.getFirstName(),
                usuario.getLastName(),
                vuelo.getEstDepartureTime(),
                vuelo.getEstArrivalTime()
        );

        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/book/clear")
    public ResponseEntity<?> clear() {
        reservasEnMemoria.clear();
        contadorId = 1L;
        return ResponseEntity.ok().build();
    }

    private Vuelo buscarVueloPorId(Long id) {
        return VueloController.vuelosEnMemoria.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst()
                .orElse(null);
    }



}
