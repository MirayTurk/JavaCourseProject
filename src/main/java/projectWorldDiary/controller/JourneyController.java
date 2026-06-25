package projectWorldDiary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import projectWorldDiary.model.Journey;
import projectWorldDiary.repository.JourneyRepository;

@Controller
public class JourneyController {
	@Autowired
	private JourneyRepository journeyRepository;

	@GetMapping("/journeys")
	public String getAllJourneys(Model model) {
		model.addAttribute("journeys", journeyRepository.findAll());
		return "journeys";
	}
	@GetMapping("/journeys/add")
    public String showAddJourneyForm(Model model, HttpSession session) { 
       
        Long userId = (Long) session.getAttribute("loggedInUserId");
        if (userId == null) {
            return "redirect:/register";
        }
        model.addAttribute("journey", new Journey());
        return "add_journey";
    }
	@PostMapping("/journeys/save")
	public String saveJourney(@ModelAttribute("journey") Journey journey, Model model) {
		
		if (journey.getStartDate() != null && journey.getEndDate() != null) {
			if (journey.getEndDate().isBefore(journey.getStartDate())) {
				
				model.addAttribute("errorMessage", "Error: End date cannot be before the start date!");
				return "add_journey"; 
			}
		}
		journeyRepository.save(journey);
		return "redirect:/journeys";
	}
	@GetMapping("/journeys/delete/{id}")
	public String deleteJourney(@PathVariable("id") Long id) {
		journeyRepository.deleteById(id);
		return "redirect:/journeys";
	}
}