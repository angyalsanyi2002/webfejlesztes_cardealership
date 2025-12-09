package com.local.cardealership.controller;

import com.local.cardealership.data.UserRepository;
import com.local.cardealership.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "user-list";
    }

    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));
        model.addAttribute("user", user);
        model.addAttribute("roles", new String[]{"ROLE_USER", "ROLE_ADMIN"});
        return "user-form";
    }

    @PostMapping("/users/save")
    public String saveUser(User user, @RequestParam("role") String role) {
        User existingUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + user.getId()));
        existingUser.setRole(role);
        existingUser.setFullName(user.getFullName());
        existingUser.setEmail(user.getEmail());
        existingUser.setUsername(user.getUsername());
        userRepository.save(existingUser);
        return "redirect:/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        User userToDelete = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));

        if ("ROLE_ADMIN".equals(userToDelete.getRole())) {
            if (userRepository.countByRole("ROLE_ADMIN") <= 1) {
                redirectAttributes.addFlashAttribute("error", "Az utolsó adminisztrátor nem törölhető!");
                return "redirect:/users";
            }
        }

        userRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "A felhasználó sikeresen törölve.");
        return "redirect:/users";
    }
}
