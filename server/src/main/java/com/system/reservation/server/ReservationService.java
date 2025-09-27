package com.system.reservation.server;

import com.system.reservation.dao.ReservationDAO;
import com.system.reservation.dao.CustomerDAO;
import com.system.reservation.dao.RoomDAO;
import com.system.reservation.model.Reservation;
import com.system.reservation.model.Customer;
import com.system.reservation.model.Room;

import java.util.List;

public class ReservationService {

    private final ReservationDAO reservationDAO;
    private final CustomerDAO customerDAO;
    private final RoomDAO roomDAO;

    public ReservationService() {
        this.reservationDAO = new ReservationDAO();
        this.customerDAO = new CustomerDAO();
        this.roomDAO = new RoomDAO();
    }

    public boolean createReservation(Reservation reservation) {
        return reservationDAO.createReservation(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationDAO.getAllReservations();
    }

    public boolean updateReservation(Reservation reservation) {
        return reservationDAO.updateReservation(reservation);
    }

    public boolean deleteReservation(int reservationId) {
        return reservationDAO.deleteReservation(reservationId);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public List<Room> getAllRooms() {
        return roomDAO.getAllRooms();
    }

}