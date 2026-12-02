package com.fodediakite.java.spingboot_quizzapp.model;

import java.util.List;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;

    // One quizz is composed of many questions, but a question can belong to many
    // quizzes. So we have a many-to-many relationship between Quiz and Question.
    @ManyToMany
    private List<Question> questions;

}
