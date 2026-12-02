package com.fodediakite.java.spingboot_quizzapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fodediakite.java.spingboot_quizzapp.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {
}
