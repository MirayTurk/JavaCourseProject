package projectWorldDiary.controller;

import java.util.ArrayList; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import projectWorldDiary.model.Journey;
import projectWorldDiary.model.Memory;
import projectWorldDiary.repository.JourneyRepository;
import projectWorldDiary.repository.MemoryRepository;

@Controller 
public class MemoryController {

	@Autowired 
	private MemoryRepository memoryRepository;
	
	@Autowired
	private JourneyRepository journeyRepository;
	
	@GetMapping("/memories") 
	public String getAllMemories(Model model) {
	    model.addAttribute("memories" , memoryRepository.findAll());
		return "memories"; 
	}	
	@GetMapping("/memories/add")  
	public String addMemories(Model model) {
		model.addAttribute("memory", new Memory());
	
		ArrayList<Journey> journeyList = new ArrayList<>(journeyRepository.findAll());
		model.addAttribute("journeys", journeyList); 
		return "add_memory";
	}
	@PostMapping("/memories/save") 
	public String saveMemories(@ModelAttribute("memory") Memory memory) {
		memoryRepository.save(memory);
		return "redirect:/memories"; 
	}
	@GetMapping("/memories/delete/{id}")  
	public String deleteMemory(@PathVariable("id")Long id) {
		memoryRepository.deleteById(id);
		return "redirect:/memories";
	}
}