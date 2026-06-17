package projectWorldDiary.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import projectWorldDiary.model.Journey;
import projectWorldDiary.repository.JourneyRepository;

@Controller
public class JourneyController {

    @Autowired
    private JourneyRepository journeyRepository;

    @GetMapping("/journeys")
    public String getAllJourneys(Model model) {
    	return "journeys"; 
    }

    @GetMapping("/journeys/add")
    public String showAddJourneyForm(Model model) {
        model.addAttribute("journey", new Journey());
        return "add_journey"; 
    }

    @PostMapping("/journeys/save")
    public String saveJourney(@ModelAttribute("journey") Journey journey) {
        journeyRepository.save(journey);
        return "redirect:/journeys";
    }

    @GetMapping("/journeys/delete/{id}")
    public String deleteJourney(@PathVariable("id") Long id) {
        journeyRepository.deleteById(id);
        return "redirect:/journeys";
    }
}