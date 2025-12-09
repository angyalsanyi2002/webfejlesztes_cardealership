package com.local.cardealership.controller;

import com.local.cardealership.data.CarRepository;
import com.local.cardealership.data.ManufacturerRepository;
import com.local.cardealership.entity.Car;
import com.local.cardealership.entity.CarStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Controller
public class CarController {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private CarRepository carRepository;
    @Autowired
    private ManufacturerRepository manufacturerRepository;

    @GetMapping("/car/new")
    public String showCreateForm(Model model) {
        model.addAttribute("car", new Car());
        model.addAttribute("manufacturers", manufacturerRepository.findAll());
        model.addAttribute("statuses", CarStatus.values());
        return "car-form";
    }

    @PostMapping("/car/save")
    public String saveCar(@ModelAttribute("car") Car carFromForm, @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Car carToSave = carFromForm.getId() != null ?
                carRepository.findById(carFromForm.getId()).orElseThrow(() -> new IllegalArgumentException("Invalid car Id:" + carFromForm.getId()))
                : new Car();

        carToSave.setModel(carFromForm.getModel());
        carToSave.setPrice(carFromForm.getPrice());
        carToSave.setManufacturingYear(carFromForm.getManufacturingYear());
        carToSave.setStatus(carFromForm.getStatus());
        carToSave.setManufacturer(carFromForm.getManufacturer());

        if (imageFile != null && !imageFile.isEmpty()) {
            String originalFilename = StringUtils.cleanPath(imageFile.getOriginalFilename());
            String fileExtension = StringUtils.getFilenameExtension(originalFilename);
            String newFilename = UUID.randomUUID().toString() + "." + fileExtension;

            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(newFilename);
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            carToSave.setImageFilename(newFilename);
        }
        carRepository.save(carToSave);
        return "redirect:/";
    }

    @GetMapping("/car/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid car Id:" + id));

        model.addAttribute("car", car);
        model.addAttribute("manufacturers", manufacturerRepository.findAll());
        model.addAttribute("statuses", CarStatus.values());

        return "car-form";
    }

    @GetMapping("/car/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        carRepository.deleteById(id);
        return "redirect:/";
    }

    @PostMapping("/car/status")
    public String updateCarStatus(@RequestParam Long id, @RequestParam CarStatus status) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid car Id:" + id));
        car.setStatus(status);
        carRepository.save(car);
        return "redirect:/";
    }
}
