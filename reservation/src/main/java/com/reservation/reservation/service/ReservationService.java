package com.reservation.reservation.service;



import com.reservation.reservation.model.Reservation;
import com.reservation.reservation.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Long reservationId) {
        return reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + reservationId));
    }

    public List<Reservation> searchReservationsByCustomerName(String customerName) {
        return reservationRepository.findByCustomerNameContainingIgnoreCase(customerName);
    }

    public Reservation createReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    public Reservation updateReservation(Long reservationId, Reservation reservationDetails) {
        Reservation existingReservation = getReservationById(reservationId);

        reservationDetails.setId(existingReservation.getId());
        return reservationRepository.save(reservationDetails);
    }

    public void deleteReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }
}