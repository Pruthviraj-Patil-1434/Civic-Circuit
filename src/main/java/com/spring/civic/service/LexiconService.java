package com.spring.civic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.civic.model.Lexicon;
import com.spring.civic.repo.LexiconRepo;

@Service
public class LexiconService {
	
	@Autowired
	LexiconRepo lexiconRepo;
	
	
	public void insertLexicon(Lexicon lexicon) {
		lexiconRepo.save(lexicon);
	}
	
	public List<Lexicon> getLexicons() {
		return lexiconRepo.findAll();
	}

	public Lexicon getLexiconById(int id) {
		return lexiconRepo.findById(id).orElse(null);
	}
}
