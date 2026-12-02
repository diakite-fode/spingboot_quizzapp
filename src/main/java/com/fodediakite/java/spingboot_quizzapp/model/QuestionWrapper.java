package com.fodediakite.java.spingboot_quizzapp.model;

import lombok.Data;

//This class is used to wrap the Question entity and only expose the fields that we want to send to the client. This is useful for security reasons, as we don't want to expose the right answer to the client.
@Data
public class QuestionWrapper {
    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    public QuestionWrapper(Integer id, String questionTitle, String option1, String option2, String option3,
            String option4) {
        this.id = id;
        this.questionTitle = questionTitle;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
    }

}
