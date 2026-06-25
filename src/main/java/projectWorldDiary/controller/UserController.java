package projectWorldDiary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession; // SİHİRLİ KÜTÜPHANEMİZ
import projectWorldDiary.model.User;
import projectWorldDiary.repository.UserRepository;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model, HttpSession session) { 
        
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            model.addAttribute("errorMessage", "Username cannot be empty!");
            return "register";
        }
        
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            model.addAttribute("errorMessage", "Please enter a valid email address!");
            return "register";
        }
        
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            model.addAttribute("errorMessage", "Password must be at least 6 characters long!");
            return "register";
        }
        User savedUser = userRepository.save(user);
        
        session.setAttribute("loggedInUserId", savedUser.getId());
        
        return "redirect:/journeys/add"; 
    }
}