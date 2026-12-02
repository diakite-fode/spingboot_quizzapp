package com.fodediakite.java.spingboot_quizzapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fodediakite.java.spingboot_quizzapp.dao.QuestionDao;
import com.fodediakite.java.spingboot_quizzapp.dao.QuizDao;
import com.fodediakite.java.spingboot_quizzapp.model.Question;
import com.fodediakite.java.spingboot_quizzapp.model.Quiz;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String title, int numberOfQuestions, String category) {

        List<Question> questions = questionDao.findRandomQuestionByCategory(category, numberOfQuestions);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }
}
