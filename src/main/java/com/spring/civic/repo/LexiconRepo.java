package com.spring.civic.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.civic.model.Lexicon;


@Repository
public interface LexiconRepo extends JpaRepository<Lexicon, Integer> {

}
