package com.question.controller;

import com.question.dto.QuestionReqDTO;
import com.question.service.QuestionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/v1/question")
@AllArgsConstructor
public class QuestionController {
    private QuestionService questionService;
    @GetMapping
    public ResponseEntity<?> getAllQuestion() {
        return ResponseEntity.ok().body(questionService.getAllQuestion());
    }
    @PostMapping
    public ResponseEntity<?> addQuestion(@RequestBody QuestionReqDTO questionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questionService.createNewQuestion(questionDTO));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<?> getQuestionByQuizId(@PathVariable Long quizId) {
        return  ResponseEntity.ok(questionService.getAllQuestionByQuizId(quizId));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getQuestionById(@PathVariable String id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(@PathVariable String id, @RequestBody QuestionReqDTO questionDTO) {
        return ResponseEntity.ok(questionService.updateQuestion(id,questionDTO));
    }
}
