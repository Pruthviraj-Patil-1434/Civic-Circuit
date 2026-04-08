package com.spring.civic.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.civic.model.Article;

@Repository
public interface ArticelRepo extends JpaRepository<Article, Integer> {
	
	Article findByLexiconId(int lexiconId);
}
