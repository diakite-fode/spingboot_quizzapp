package com.fodediakite.java.spingboot_quizzapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fodediakite.java.spingboot_quizzapp.dao.QuestionDao;
import com.fodediakite.java.spingboot_quizzapp.dao.QuizDao;
import com.fodediakite.java.spingboot_quizzapp.model.Question;
import com.fodediakite.java.spingboot_quizzapp.model.QuestionWrapper;
import com.fodediakite.java.spingboot_quizzapp.model.Quiz;
import com.fodediakite.java.spingboot_quizzapp.model.Response;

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

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questions = quiz.get().getQuestions();
        List<QuestionWrapper> questionForUser = new ArrayList<>();

        // Convert Question to QuestionWrapper
        for (Question question : questions) {
            QuestionWrapper questionWrapper = new QuestionWrapper(question.getId(), question.getQuestionTitle(),
                    question.getOption1(), question.getOption2(), question.getOption3(), question.getOption4());
            questionForUser.add(questionWrapper);
        }

        return new ResponseEntity<>(questionForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
        Quiz quiz = quizDao.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int score = 0;
        int i = 0;

        for (Response res : response) {
            if (res.getResponse().equals(questions.get(i).getRightAnswer())) {
                score++;
            }

            i++;
        }
        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
