package com.quiz.service;

import java.util.List;

import com.quiz.dto.QuizDTO;
import com.quiz.dto.QuizReqDTO;

// Interface defining the contract for QuizService
public interface QuizService {

    // Method to fetch all quizzes
    List<QuizDTO> getAllQuiz();

    // Method to add a new quiz
    String addQuiz(QuizReqDTO quizDTO);

    // Method to update an existing quiz by its ID
    QuizDTO updateQuiz(String id, QuizDTO quizDTO);

    // Method to delete a quiz by its ID
    String deleteQuiz(String id);

    // Method to fetch a specific quiz by its ID
    QuizDTO getQuiz(String id);
}