package com.local.cardealership.data;

import com.local.cardealership.entity.Car;
import com.local.cardealership.entity.Reservation;
import com.local.cardealership.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT r FROM Reservation r JOIN FETCH r.user JOIN FETCH r.car c JOIN FETCH c.manufacturer ORDER BY r.requestDate DESC")
    List<Reservation> findAllWithDetails();

    Optional<Reservation> findByCarAndStatus(Car car, ReservationStatus status);
}
