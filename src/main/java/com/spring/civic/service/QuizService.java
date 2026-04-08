package com.spring.civic.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.civic.dtos.QuizDTO;
import com.spring.civic.dtos.UserDTO;
import com.spring.civic.model.Quiz;
import com.spring.civic.model.UserDetails;
import com.spring.civic.repo.QuizRepo;
import com.spring.civic.repo.UserDetailsRepo;

@Service
public class QuizService {

	@Autowired
	QuizRepo quizRepo;

	@Autowired
	UserDetailsRepo userDetailsRepo;

	@Autowired
	ModelMapper modelMapper;

	public void insertQuetion(QuizDTO quiz) {
		Quiz quetion=modelMapper.map(quiz, Quiz.class);
		quizRepo.save(quetion);
	}

	public ArrayList<QuizDTO> getQuetions() {
		ArrayList<QuizDTO> quetions = new ArrayList<>();
		Random random = new Random();
		int th = 0;
		Quiz quetion = new Quiz();
		while (th < 10) {
			quetion = quizRepo.findQuizByQid(random.nextInt(1, 11));
			QuizDTO quizdto = modelMapper.map(quetion, QuizDTO.class);
			quetions.add(quizdto);
			th++;
		}
		return quetions;
	}

	public String generateRandomCode(int length) {
		Random random = new Random();
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < length; i++) {
			sb.append(chars.charAt(random.nextInt(chars.length())));
		}
		return sb.toString();
	}

	public Map<String, Boolean> submitQuiz(Map<String, String> answers, String email) {

	    Map<String, Boolean> result = new HashMap<>();

	    UserDetails user = userDetailsRepo.findById(email).orElseThrow();
	    int attemptedBefore = user.getAttempted();
	    int factorBefore = user.getFactor();
	    int gamesplayed=0;
	    int correctCount = 0;

	    for (Map.Entry<String, String> entry : answers.entrySet()) {
	    	
	    	//System.out.println(entry.getKey()+" :"+entry.getValue());
	    	
	        int qid = Integer.parseInt(entry.getKey());
	        String userAns = entry.getValue();

	        Quiz question = quizRepo.findQuizByQid(qid);

	        boolean isCorrect = userAns.equalsIgnoreCase(question.getRightanswer());
	        result.put(entry.getKey(), isCorrect);

	        if (isCorrect) {
	            correctCount++;
	        }
	    }

	    int totalAttempted = attemptedBefore + answers.size();
	    int totalCorrect = factorBefore + correctCount;

	    float accuracy = ((float) totalCorrect / totalAttempted) * 100;
	    user.setGamesCompleted(gamesplayed+1);
	    user.setAttempted(totalAttempted);
	    user.setFactor(totalCorrect);
	    user.setAccuracyRate(accuracy);
	    
	    userDetailsRepo.save(user);

	    return result;
	}

	
	
}
