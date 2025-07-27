package com.question.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * Entity class representing a question in the system.
 */
@Document(collection = "questions") // Maps this class to the "questions" collection in MongoDB.
@Setter
@Getter
public class Question {

    @Id // Marks this field as the primary key for the document.
    private String id;

    /**
     * The ID of the quiz to which this question belongs.
     */
    private String quizId;

    /**
     * The text of the question.
     */
    private String questionText;

    /**
     * The list of options available for this question.
     */
    private List<String> options;

    /**
     * The correct answer for this question.
     */
    private String correctAnswer;
}