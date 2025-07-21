package com.quiz.controller;

import com.quiz.dto.QuizDTO;
import com.quiz.dto.QuizReqDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quiz.service.QuizService;

import lombok.AllArgsConstructor;

// Marks this class as a REST controller and maps it to handle HTTP requests
@RestController
@RequestMapping("/api/v1/quiz") // Base URL for all endpoints in this controller
@AllArgsConstructor // Generates a constructor with all fields as parameters
public class QuizController {

    // Service layer dependency for handling business logic
    private QuizService quizService;

    // Endpoint to fetch all quizzes
    @GetMapping
    public ResponseEntity<?> getAllQuiz() {
        // Returns a list of all quizzes with HTTP 200 status
        return ResponseEntity.ok(quizService.getAllQuiz());
    }

    // Endpoint to create a new quiz
    @PostMapping
    public ResponseEntity<?> createNewQuiz(@Valid @RequestBody QuizReqDTO DTO) {
        // Validates the request body and creates a new quiz, returning HTTP 201 status
        return ResponseEntity.status(HttpStatus.CREATED).body(quizService.addQuiz(DTO));
    }

    // Endpoint to update an existing quiz by ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuiz(@PathVariable String id, @RequestBody QuizDTO quizDTO) {
        // Updates the quiz and returns the updated quiz with HTTP 201 status
        return ResponseEntity.status(HttpStatus.CREATED).body(quizService.updateQuiz(id, quizDTO));
    }

    // Endpoint to delete a quiz by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable String id) {
        // Deletes the quiz and returns a confirmation message with HTTP 200 status
        return ResponseEntity.status(HttpStatus.OK).body(quizService.deleteQuiz(id));
    }

    // Endpoint to fetch a specific quiz by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getQuiz(@PathVariable String id) {
        // Returns the requested quiz with HTTP 200 status
        return ResponseEntity.ok(quizService.getQuiz(id));
    }
}