package com.spring.civic.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.civic.model.Lexicon;
import com.spring.civic.service.LexiconService;

@RestController
@RequestMapping("/lexicon")
public class LexiconController {
	
	
		@Autowired
		LexiconService lexiconService;
	
	@GetMapping("/test")
	public String test() {
		return "Lexicon Controller is working";
	}
	
	@GetMapping("/{id}")
	public Lexicon getLexiconById(@PathVariable int id) {
		return lexiconService.getLexiconById(id);
	}
	
	@PostMapping("/save")
	public String saveLexicon(@RequestBody Lexicon lexicon) {
		lexiconService.insertLexicon(lexicon);
		return "Lexicon saved successfully";
	}
	
	
}
