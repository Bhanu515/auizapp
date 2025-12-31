package com.Microservice.quizapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Microservice.quizapp.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
