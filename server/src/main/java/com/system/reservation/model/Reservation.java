package com.system.reservation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
    private int reservationId;
    private int customerId;
    private int roomId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String status;
}