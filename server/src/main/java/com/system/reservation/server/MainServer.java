package com.system.reservation.server;

import com.system.reservation.model.Reservation;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MainServer {

    private final ReservationService reservationService;

    public MainServer() {
        this.reservationService = new ReservationService();
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(ServerConfig.SERVER_PORT)) {
            System.out.println("Server started on port " + ServerConfig.SERVER_PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Manejo de cliente en un hilo separado
                new Thread(() -> handleClient(clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket socket) {
        try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

            // Ejemplo: recibir una reserva y guardarla
            Object obj = in.readObject();
            if (obj instanceof Reservation) {
                Reservation reservation = (Reservation) obj;
                boolean success = reservationService.createReservation(reservation);
                out.writeObject(success ? "Reservation created successfully" : "Error creating reservation");
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new MainServer().start();
    }
}