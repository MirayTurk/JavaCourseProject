package projectWorldDiary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import projectWorldDiary.model.Memory;
import projectWorldDiary.repository.CategoryRepository; 
import projectWorldDiary.repository.JourneyRepository;
import projectWorldDiary.repository.MemoryRepository;

@Controller 
public class MemoryController {

	@Autowired 
	private MemoryRepository memoryRepository;
	
	@Autowired
	private JourneyRepository journeyRepository;
	
	@Autowired
	private CategoryRepository categoryRepository; 
	@GetMapping("/memories")
	public String listMemories(@RequestParam(name = "categoryId", required = false) Long categoryId, Model model) {
	    
	    model.addAttribute("allCategories", categoryRepository.findAll());
	    model.addAttribute("selectedCategoryId", categoryId);
	    
	    if (categoryId != null) {
	        
	        model.addAttribute("memories", memoryRepository.findByCategoriesId(categoryId));
	    } else {
	        model.addAttribute("memories", memoryRepository.findAll());
	    }
	    
	    return "memories";
	}
	@GetMapping("/memories/category/{id}")
	public String listMemoriesByCategory(@PathVariable("id") Long id, Model model) {
	    model.addAttribute("allCategories", categoryRepository.findAll());
	    model.addAttribute("selectedCategoryId", id); 
	    model.addAttribute("memories", memoryRepository.findByCategoriesId(id));
	    return "memories";
	}
	@GetMapping("/memories/add")  
	public String addMemories(Model model) {
		
		
		model.addAttribute("memory", new Memory());
		model.addAttribute("journeys", journeyRepository.findAll()); 
		model.addAttribute("allCategories", categoryRepository.findAll()); 
		
		return "add_memory";
	}
	@PostMapping("/memories/save") 
	public String saveMemories(@ModelAttribute("memory") Memory memory) {
		
		memoryRepository.save(memory);
		return "redirect:/memories"; 
	}
	@GetMapping("/memories/delete/{id}")  
	public String deleteMemory(@PathVariable("id") Long id) {
		memoryRepository.deleteById(id);
		return "redirect:/memories";
	}
}