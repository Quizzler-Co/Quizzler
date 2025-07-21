package com.question.service;

import com.question.dto.QuestionDTO;
import com.question.dto.QuestionReqDTO;

import java.util.List;

public interface QuestionService {
    List<QuestionDTO> getAllQuestion();
    String createNewQuestion(QuestionReqDTO questionDTO);

    List<QuestionDTO> getAllQuestionByQuizId(Long quizId);

    QuestionDTO getQuestionById(String id);
    String updateQuestion(String id,QuestionReqDTO questionDTO);
}
