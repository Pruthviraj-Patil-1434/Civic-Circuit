package com.spring.civic.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.civic.model.Quiz;
import java.util.List;


@Repository
public interface QuizRepo extends JpaRepository<Quiz, Integer>{
		
		public Quiz findQuizByQid(int qid);
}
