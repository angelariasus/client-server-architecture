package com.system.reservation.dao;

import com.system.reservation.model.Reservation;
import com.system.reservation.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    // Crear una reserva
    public boolean createReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations (reservation_id, customer_id, room_id, start_date, end_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservation.getReservationId());
            stmt.setInt(2, reservation.getCustomerId());
            stmt.setInt(3, reservation.getRoomId());
            stmt.setTimestamp(4, Timestamp.valueOf(reservation.getStartDate()));
            stmt.setTimestamp(5, Timestamp.valueOf(reservation.getEndDate()));
            stmt.setString(6, reservation.getStatus());

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer todas las reservas
    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservations";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                reservations.add(new Reservation(
                        rs.getInt("reservation_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("room_id"),
                        rs.getTimestamp("start_date").toLocalDateTime(),
                        rs.getTimestamp("end_date").toLocalDateTime(),
                        rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reservations;
    }

    // Actualizar reserva
    public boolean updateReservation(Reservation reservation) {
        String sql = "UPDATE reservations SET customer_id=?, room_id=?, start_date=?, end_date=?, status=? WHERE reservation_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservation.getCustomerId());
            stmt.setInt(2, reservation.getRoomId());
            stmt.setTimestamp(3, Timestamp.valueOf(reservation.getStartDate()));
            stmt.setTimestamp(4, Timestamp.valueOf(reservation.getEndDate()));
            stmt.setString(5, reservation.getStatus());
            stmt.setInt(6, reservation.getReservationId());

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar reserva
    public boolean deleteReservation(int reservationId) {
        String sql = "DELETE FROM reservations WHERE reservation_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservationId);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}