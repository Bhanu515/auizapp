package com.Microservice.quizapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Microservice.quizapp.dao.QuestionDao;
import com.Microservice.quizapp.model.Question;

@Service
public class QuestionService {

	@Autowired
	QuestionDao questionDao;

	public ResponseEntity<List<Question>> getAllQuestions() {
		try {

			return new ResponseEntity(questionDao.findAll(), HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);

	}

	public ResponseEntity<List<Question>> getQuestionbyid(int id) {

		System.out.println("Integer Id = " + id);

		try {
			return new ResponseEntity(questionDao.findById(id), HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity(new ArrayList<>(), HttpStatus.NOT_FOUND);
	}

	public ResponseEntity<String> addQuestion(Question question) {
		// TODO Auto-generated method stub

		try {
			questionDao.save(question);
			return new ResponseEntity<>("success", HttpStatus.CREATED);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity<>("Invalid Data", HttpStatus.BAD_REQUEST);

	}

	public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
		// TODO Auto-generated method stub
		try {

			return new ResponseEntity(questionDao.findByCategory(category), HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity(new ArrayList<>(), HttpStatus.NOT_FOUND);
	}

}
