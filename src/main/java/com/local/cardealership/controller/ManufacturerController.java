package com.local.cardealership.controller;

import com.local.cardealership.data.CarRepository;
import com.local.cardealership.entity.Manufacturer;
import com.local.cardealership.data.ManufacturerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ManufacturerController {

    @Autowired
    private ManufacturerRepository manufacturerRepository;

    @Autowired
    private CarRepository carRepository;

    @GetMapping("/manufacturers")
    public String listManufacturers(Model model) {
        model.addAttribute("manufacturers", manufacturerRepository.findAll());
        return "manufacturer-list";
    }

    @GetMapping("/manufacturer/new")
    public String showCreateForm(Model model) {
        model.addAttribute("manufacturer", new Manufacturer());
        return "manufacturer-form";
    }

    @PostMapping("/manufacturer/save")
    public String saveManufacturer(@ModelAttribute("manufacturer") Manufacturer manufacturer) {
        manufacturerRepository.save(manufacturer);
        return "redirect:/manufacturers";
    }

    @GetMapping("/manufacturer/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Manufacturer manufacturer = manufacturerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Id: " + id));
        model.addAttribute("manufacturer", manufacturer);
        return "manufacturer-form";
    }

    @GetMapping("/manufacturer/delete/{id}")
    public String deleteManufacturer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (carRepository.existsByManufacturerId(id)) {
            redirectAttributes.addFlashAttribute("error", "Ez a gyártó nem törölhető, mert autók tartoznak hozzá!");
            return "redirect:/manufacturers";
        }

        manufacturerRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "A gyártó sikeresen törölve.");
        return "redirect:/manufacturers";
    }
}
