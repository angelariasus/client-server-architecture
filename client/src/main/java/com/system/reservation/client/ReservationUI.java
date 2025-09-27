package com.system.reservation.client;

import com.system.reservation.model.Reservation;

import java.time.LocalDateTime;
import java.util.Scanner;

public class ReservationUI {

    private final Scanner scanner = new Scanner(System.in);

    public Reservation getReservationFromUser() {
        System.out.println("=== Create a New Reservation ===");

        System.out.print("Reservation ID: ");
        int reservationId = Integer.parseInt(scanner.nextLine());

        System.out.print("Customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());

        System.out.print("Room ID: ");
        int roomId = Integer.parseInt(scanner.nextLine());

        System.out.print("Start date (yyyy-MM-ddTHH:mm): ");
        LocalDateTime startDate = LocalDateTime.parse(scanner.nextLine());

        System.out.print("End date (yyyy-MM-ddTHH:mm): ");
        LocalDateTime endDate = LocalDateTime.parse(scanner.nextLine());

        System.out.print("Status (CONFIRMED/CANCELLED): ");
        String status = scanner.nextLine();

        return new Reservation(reservationId, customerId, roomId, startDate, endDate, status);
    }
}
