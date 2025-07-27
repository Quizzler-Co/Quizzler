package com.question.controller;

import com.question.dto.QuestionReqDTO;
import com.question.service.QuestionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing questions.
 */
@RestController
@RequestMapping("/api/v1/question")
@AllArgsConstructor
public class QuestionController {

    private QuestionService questionService;

    /**
     * Retrieves all questions.
     *
     * @return a ResponseEntity containing the list of all questions.
     */
    @GetMapping
    public ResponseEntity<?> getAllQuestion() {
        return ResponseEntity.ok().body(questionService.getAllQuestion());
    }

    /**
     * Adds a new question.
     *
     * @param questionDTO the data transfer object containing question details.
     * @return a ResponseEntity with the status CREATED and the result of the creation process.
     */
    @PostMapping
    public ResponseEntity<?> addQuestion(@RequestBody QuestionReqDTO questionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questionService.createNewQuestion(questionDTO));
    }

    /**
     * Retrieves all questions associated with a specific quiz.
     *
     * @param quizId the ID of the quiz.
     * @return a ResponseEntity containing the list of questions for the specified quiz.
     */
    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<?> getQuestionByQuizId(@PathVariable String quizId) {
        return ResponseEntity.ok(questionService.getAllQuestionByQuizId(quizId));
    }

    /**
     * Retrieves a specific question by its ID.
     *
     * @param id the ID of the question.
     * @return a ResponseEntity containing the question details.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getQuestionById(@PathVariable String id) {
        System.out.println("Quiz ID received: " + id);
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }

    /**
     * Updates an existing question.
     *
     * @param id the ID of the question to update.
     * @param questionDTO the data transfer object containing updated question details.
     * @return a ResponseEntity with the result of the update process.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(@PathVariable String id, @RequestBody QuestionReqDTO questionDTO) {
        return ResponseEntity.ok(questionService.updateQuestion(id, questionDTO));
    }
}