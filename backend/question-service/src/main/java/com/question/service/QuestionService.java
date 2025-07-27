package com.question.service;

import com.question.dto.QuestionDTO;
import com.question.dto.QuestionReqDTO;

import java.util.List;

/**
 * Service interface for managing questions.
 */
public interface QuestionService {

    /**
     * Retrieves all questions.
     *
     * @return a list of all questions as QuestionDTO objects.
     */
    List<QuestionDTO> getAllQuestion();

    /**
     * Creates a new question.
     *
     * @param questionDTO the data transfer object containing question details.
     * @return a string indicating the result of the creation process.
     */
    String createNewQuestion(QuestionReqDTO questionDTO);

    /**
     * Retrieves all questions associated with a specific quiz.
     *
     * @param quizId the ID of the quiz.
     * @return a list of questions as QuestionDTO objects.
     */
    List<QuestionDTO> getAllQuestionByQuizId(String quizId);

    /**
     * Retrieves a specific question by its ID.
     *
     * @param id the ID of the question.
     * @return the question as a QuestionDTO object.
     */
    QuestionDTO getQuestionById(String id);

    /**
     * Updates an existing question.
     *
     * @param id the ID of the question to update.
     * @param questionDTO the data transfer object containing updated question details.
     * @return a string indicating the result of the update process.
     */
    String updateQuestion(String id, QuestionReqDTO questionDTO);
}

