package com.question.repository;

import com.question.entity.Question;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for managing Question entities in MongoDB.
 */
@Repository
public interface QuestionRepository extends MongoRepository<Question, String> {

    /**
     * Checks if a question with the given text and quiz ID already exists.
     *
     * @param text the text of the question.
     * @param quizId the ID of the quiz.
     * @return true if a question with the given text and quiz ID exists, false otherwise.
     */
    Boolean existsByQuestionTextAndQuizId(String text, String quizId);

    /**
     * Retrieves all questions associated with a specific quiz ID.
     *
     * @param quizId the ID of the quiz.
     * @return a list of questions for the specified quiz.
     */
    List<Question> findAllByQuizId(String quizId);
}