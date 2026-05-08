package org.example.Reserva;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Reserva {
    private Long id;
    private Long flightId;
    private Long customerId;
    private String customerFullName;
    private LocalDateTime bookingDate;
}
