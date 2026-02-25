package com.example.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BookController {
	
	@Autowired
	BookRepository repo;
	
	@GetMapping("/register")
	public String Books() {
		return "register";
	}
	
	@PostMapping("/register")
	public String addBook(@ModelAttribute Book b, Model model) {
		repo.save(b);
		model.addAttribute("msg","Book Added Successfully");
		return "success";
	}
	
	@GetMapping("/view")
	public String showBooks(Model model) {
		model.addAttribute("books",repo.findAll());
		return "view";
	}
	
	
	//search page
	@GetMapping("/search")
	public String openSearch() {
		return  "search";
	}
	//searaching book 
	@PostMapping("/search")
	public String searchBook( @ModelAttribute Book b , Model model) {
		
		Book book = repo.findById(b.getId()).orElse(null);
		
		if(book !=null) {
			model.addAttribute("book" , book);
			return "searchResult";
		}
		else {
			model.addAttribute("error" , "Book not found");
			return "redirect:/search";
		}
	}
	

	@GetMapping("/delete/{id}")
	public String deleteRecord(@PathVariable int id) {
		
		repo.deleteById(id);
		return "redirect:/view";
		
	}
	
	@GetMapping("/edit/{id}")
	public String editData(@PathVariable int id, Model model) {
		
		Book b = repo.findById(id).orElse(null);
		
		model.addAttribute("book", b);
		return "edit";
		
	}
	
	@PostMapping("/update")
	public String updateData(@ModelAttribute Book b) {
		
		repo.save(b);
		return "redirect:/view";
		
	}
	
	
}
