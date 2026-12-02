package com.fodediakite.java.spingboot_quizzapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fodediakite.java.spingboot_quizzapp.model.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

}
