package projectWorldDiary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import projectWorldDiary.repository.JourneyRepository;

@Controller
public class LocationController {

    @Autowired
    private JourneyRepository journeyRepository; 

    @GetMapping("/locations")
    public String listLocations(Model model) {
        model.addAttribute("journeys", journeyRepository.findAll());
        return "locations";
    }
}