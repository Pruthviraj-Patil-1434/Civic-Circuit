package com.spring.civic.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.civic.dtos.ArticleDTO;
import com.spring.civic.model.Article;
import com.spring.civic.model.Lexicon;
import com.spring.civic.service.ArticleService;
import com.spring.civic.service.LexiconService;

@RestController
@RequestMapping("/articles")
public class ArticleController {

	@Autowired
	ArticleService articleService;

	@Autowired
	ModelMapper modelMapper;

	@Autowired
	LexiconService lexiconService;

	@GetMapping("/{id}")
	public Article getArticleByLexiconId(@PathVariable int id) {
		return articleService.getArticleById(id);
	}

	@PostMapping("/save")
	public void saveArticle(@RequestBody ArticleDTO article) {

		System.out.println("ArticleDTO: " + article);

		Lexicon lexicon = lexiconService.getLexiconById(article.getLexiconId());

		Article articleEntity = new Article();
		articleEntity.setATitle(article.getaTitle());
		articleEntity.setANumber(article.getaNumber());
		articleEntity.setADesc(article.getaDesc());

		articleEntity.setLexicon(lexicon);
		articleService.saveArticle(articleEntity);
	}

}
