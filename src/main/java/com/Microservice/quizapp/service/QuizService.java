package com.Microservice.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Microservice.quizapp.dao.QuestionDao;
import com.Microservice.quizapp.dao.QuizDao;
import com.Microservice.quizapp.model.Question;
import com.Microservice.quizapp.model.QuestionWrapper;
import com.Microservice.quizapp.model.Quiz;
import com.Microservice.quizapp.model.Response;

@Service

public class QuizService {

	@Autowired
	QuizDao quizDao;

	@Autowired
	QuestionDao questionDao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		// TODO Auto-generated method stub

		try {
			List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

			Quiz quiz = new Quiz();

			quiz.setTitle(title);
			quiz.setQuestions(questions);
			quizDao.save(quiz);
			return new ResponseEntity<>("Success", HttpStatus.CREATED);
		} catch (Exception err) {
			err.printStackTrace();
		}
		return new ResponseEntity(HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		// TODO Auto-generated method stub

		try {

			Optional<Quiz> quiz = quizDao.findById(id);
			List<Question> questionsFromDB = quiz.get().getQuestions();
			List<QuestionWrapper> questionsForUser = new ArrayList<>();

			for (Question q : questionsFromDB) {
				QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(),
						q.getOption2(), q.getOption3(), q.getOption4());
				System.out.println(q.toString());
				questionsForUser.add(qw);
				// System.out.println("Wrapper Class = " + qw.toString());
				// System.out.println(questionsForUser.size());
			}

			return new ResponseEntity(questionsForUser, HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity(HttpStatus.NOT_FOUND);
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		// TODO Auto-generated method stub

		int Score = 0;

		for (Response r : responses) {
			Question t = questionDao.findById(r.getId()).get();

			// System.out.println("Respnse = " + r.getResponse() + " Correct Answer = " +
			// t.getRightAnswer());
			if (t.getRightAnswer().equals(r.getResponse())) {
				Score++;
				// System.out.println(r.getId() + " " + t.getRightAnswer());
			}
			// System.out.println(Score);
		}

		return new ResponseEntity(Score, HttpStatus.OK);
	}

}
