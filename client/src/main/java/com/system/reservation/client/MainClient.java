package com.system.reservation.client;

import com.system.reservation.model.Reservation;
import com.system.reservation.util.ClientConfig;

import java.io.*;
import java.net.Socket;

public class MainClient {

    private final ReservationUI ui = new ReservationUI();

    public void start() {
        try (Socket socket = new Socket(ClientConfig.SERVER_HOST, ClientConfig.SERVER_PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            System.out.println("Connected to server at " + ClientConfig.SERVER_HOST + ":" + ClientConfig.SERVER_PORT);

            // Obtener reserva del usuario
            Reservation reservation = ui.getReservationFromUser();

            // Enviar al servidor
            out.writeObject(reservation);

            // Recibir respuesta del servidor
            Object response = in.readObject();
            System.out.println("Server response: " + response);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new MainClient().start();
    }
}
