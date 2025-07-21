package com.quiz.service.implementation;

import java.util.List;
import java.util.stream.Collectors;

import ch.qos.logback.classic.spi.IThrowableProxy;
import com.quiz.custom_exception.ResourceAlreadyExistsException;
import com.quiz.custom_exception.ResourceNotFoundException;
import com.quiz.dto.QuizReqDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.quiz.dto.QuizDTO;
import com.quiz.entity.Quiz;
import com.quiz.repository.QuizRepository;
import com.quiz.service.QuizService;

import lombok.AllArgsConstructor;

// Marks this class as a service and enables dependency injection
@Service
@AllArgsConstructor // Generates a constructor with all fields as parameters
public class QuizServiceImpl implements QuizService {

    // Repository for interacting with the database
    private QuizRepository quizRepo;

    // Mapper for converting between entities and DTOs
    private ModelMapper mapper;

    // Fetches all quizzes from the database
    @Override
    public List<QuizDTO> getAllQuiz() {
        // Retrieves all quizzes and throws an exception if none are found
        List<Quiz> quiz = quizRepo.findAll();
        if (quiz.size() == 0) {
            throw new ResourceNotFoundException("No Quiz found");
        }
        // Maps the list of Quiz entities to a list of QuizDTOs
        return quiz.stream().map(a -> mapper.map(a, QuizDTO.class)).collect(Collectors.toList());
    }

    // Fetches a specific quiz by its ID
    @Override
    public QuizDTO getQuiz(String id) {
        // Finds the quiz or throws an exception if not found
        Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        // Maps the Quiz entity to a QuizDTO
        return mapper.map(quiz, QuizDTO.class);
    }

    // Deletes a quiz by its ID
    @Override
    public String deleteQuiz(String id) {
        // Finds the quiz or throws an exception if not found
        Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        // Deletes the quiz from the database
        quizRepo.delete(quiz);
        return "Quiz deleted Successfully";
    }

    // Updates an existing quiz by its ID
    @Override
    public QuizDTO updateQuiz(String id, QuizDTO quizDTO) {
        // Finds the quiz or throws an exception if not found
        Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("No Quiz found"));
        // Maps the updated data from QuizDTO to the existing Quiz entity
        mapper.map(quizDTO, quiz);
        // Saves the updated quiz to the database
        Quiz updated = quizRepo.save(quiz);
        // Maps the updated Quiz entity to a QuizDTO
        return mapper.map(updated, QuizDTO.class);
    }

    // Adds a new quiz to the database
    @Override
    public String addQuiz(QuizReqDTO quizDTO) {
        // Checks if a quiz with the same title already exists
        if (quizRepo.existsByTitle(quizDTO.getTitle())) {
            throw new ResourceAlreadyExistsException("Title Already Exists");
        }
        // Maps the QuizReqDTO to a Quiz entity and saves it to the database
        quizRepo.save(mapper.map(quizDTO, Quiz.class));
        return "Success";
    }
}