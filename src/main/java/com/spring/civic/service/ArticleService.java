package com.spring.civic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.civic.dtos.ArticleDTO;
import com.spring.civic.model.Article;
import com.spring.civic.repo.ArticelRepo;

@Service
public class ArticleService {
	
	@Autowired
	ArticelRepo articleRepo; 
	
	public void saveArticle(Article article) {
		articleRepo.save(article);
	}
	
	public Article getArticleById(int id) {
		return articleRepo.findById(id).orElse(null);
	}
	
	public Article getArticleBylexiconId(int lexiconId) {
		return articleRepo.findByLexiconId(lexiconId);
	}
	
}
