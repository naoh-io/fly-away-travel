package org.example.Vuelo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vuelo {
    private Long id;
    private String flightNumber;
    private String airlineName;
    private Date estDepartureTime;
    private Date estArrivalTime;
    private Integer availableSeats;
}