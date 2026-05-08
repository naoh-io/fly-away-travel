package org.example.Vuelo;

import jakarta.validation.constraints.*;

import java.time.OffsetDateTime;
import java.util.Date;
import lombok.Data;

@Data
public class NewFlightRequestDTO {

    @NotBlank(message = "El número de vuelo es requerido")
    @Size(max = 6, message = "Máximo 6 caracteres")
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Solo letras mayúsculas y números")
    private String flightNumber;

    @NotBlank(message = "La aerolínea es requerida")
    private String airlineName;

    @NotNull(message = "La fecha de salida es requerida")
    private OffsetDateTime estDepartureTime;

    @NotNull(message = "La fecha de llegada es requerida")
    private OffsetDateTime estArrivalTime;

    @NotNull
    @Min(value = 1, message = "Debe haber al menos 1 asiento")
    private Integer availableSeats;
}
