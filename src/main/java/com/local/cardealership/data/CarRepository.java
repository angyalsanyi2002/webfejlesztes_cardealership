package com.local.cardealership.data;

import com.local.cardealership.entity.Car;
import com.local.cardealership.entity.CarStatus;
import com.local.cardealership.entity.Manufacturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CarRepository extends JpaRepository<Car, Long> {
    @Query("SELECT c FROM Car c JOIN FETCH c.manufacturer")
    List<Car> findAllWithManufacturer();

    boolean existsByManufacturerId(Long manufacturerId);
}
