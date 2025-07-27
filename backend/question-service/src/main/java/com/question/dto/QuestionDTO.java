package com.question.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
public class QuestionDTO {
    private String id;

    private String quizId;
    private String questionText;
    private List<String> options;
    private String correctAnswer;
}
