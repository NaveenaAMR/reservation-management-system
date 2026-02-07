package com.reservation.reservation.repository;



import com.reservation.reservation.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Search by customer name (contains, case-insensitive)
    List<Reservation> findByCustomerNameContainingIgnoreCase(String customerName);
}
