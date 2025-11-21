package com.spring.civic.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.civic.dtos.QuizDTO;
import com.spring.civic.model.Quiz;
import com.spring.civic.repo.QuizRepo;
import com.spring.civic.service.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {

	@Autowired
	QuizService quizService;

	@PostMapping("/insert")
	public String insertQuetion(@RequestBody QuizDTO quizDto) {
		try {
			quizService.insertQuetion(quizDto);
			return "Inserted";
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return "Not Inserted";
		}
	}
	
	
	@GetMapping("/quetions")
	@ResponseBody
	public ArrayList<QuizDTO> getQuetions() {

		if (!quizService.getQuetions().isEmpty()) {
			System.out.println("These are quetoins");
			return quizService.getQuetions();
		} else {
			System.out.println("No Quetions");
			return new ArrayList<QuizDTO>();
		}
	}

	@PostMapping("/submit/{email}")
	public Map<String,Boolean> submitQuiz(@RequestBody Map<String,String> answers,@PathVariable String email) {
		return quizService.submitQuiz(answers,email);
	}
	
	

}
