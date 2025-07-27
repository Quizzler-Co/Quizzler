package com.participation.service;

import com.participation.dto.QuestionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="Quiz", url = "localhost:8081")
public interface QuizClient {
    @GetMapping("/api/v1/quiz/questions/quiz/{quizId}")
    List<QuestionDTO> getQuestionsByQuizId(@PathVariable String quizId);

}
