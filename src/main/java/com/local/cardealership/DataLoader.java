package com.local.cardealership;

import com.local.cardealership.data.*;
import com.local.cardealership.entity.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired private ManufacturerRepository manufacturerRepository;
    @Autowired private CarRepository carRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder; // Use injected encoder

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setFullName("Adminisztrátor");
            admin.setEmail("admin@cardealership.com");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);

            // user: user, password: user
            User user = new User();
            user.setUsername("user");
            user.setFullName("Teszt Felhasználó");
            user.setEmail("user@cardealership.com");
            user.setPassword(passwordEncoder.encode("user"));
            user.setRole("ROLE_USER");
            userRepository.save(user);

            Manufacturer bmw = new Manufacturer();
            bmw.setName("BMW");
            bmw.setCountry("Németország");
            manufacturerRepository.save(bmw);

            Manufacturer toyota = new Manufacturer();
            toyota.setName("Toyota");
            toyota.setCountry("Japán");
            manufacturerRepository.save(toyota);

            Car car1 = new Car();
            car1.setModel("X5");
            car1.setPrice(15000000);
            car1.setManufacturingYear(2022);
            car1.setStatus(CarStatus.AVAILABLE);
            car1.setManufacturer(bmw);
            carRepository.save(car1);

            System.out.println("--- ADATOK BETÖLTVE: admin/admin és user/user ---");
        }
    }
}
