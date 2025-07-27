package com.question.service;

import com.question.custom_exception.ResourceNotFoundException;
import com.question.dto.QuestionDTO;
import com.question.dto.QuestionReqDTO;
import com.question.entity.Question;
import com.question.repository.QuestionRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing questions.
 */
@Service
@AllArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private QuestionRepository questionRepository;
    private ModelMapper modelMapper;

    /**
     * Creates a new question.
     *
     * @param questionDTO the data transfer object containing question details.
     * @return a string indicating the result of the creation process.
     * @throws ResourceNotFoundException if the question text and quiz ID already exist.
     */
    @Override
    public String createNewQuestion(QuestionReqDTO questionDTO) {
        String quizId = questionDTO.getQuizId();
        String text = questionDTO.getQuestionText();
        if (questionRepository.existsByQuestionTextAndQuizId(text, quizId)) {
            throw new ResourceNotFoundException("Question text and quiz id not found");
        }
        Question question = modelMapper.map(questionDTO, Question.class);
        questionRepository.save(question);
        return "Successfully added question";
    }

    /**
     * Retrieves all questions.
     *
     * @return a list of all questions as QuestionDTO objects.
     * @throws ResourceNotFoundException if no questions are found.
     */
    @Override
    public List<QuestionDTO> getAllQuestion() {
        List<Question> questions = questionRepository.findAll();
        if (questions.isEmpty()) {
            throw new ResourceNotFoundException("No questions found");
        }
        return questions.stream()
                .map(question -> modelMapper.map(question, QuestionDTO.class))
                .collect(Collectors.toList());
    }

    /**
     * Updates an existing question.
     *
     * @param id the ID of the question to update.
     * @param questionDTO the data transfer object containing updated question details.
     * @return a string indicating the result of the update process.
     * @throws ResourceNotFoundException if the question is not found.
     */
    @Override
    public String updateQuestion(String id, QuestionReqDTO questionDTO) {
        Question q = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        modelMapper.map(questionDTO, q);
        questionRepository.save(q);
        return "Question updated successfully";
    }

    /**
     * Retrieves a specific question by its ID.
     *
     * @param id the ID of the question.
     * @return the question as a QuestionDTO object.
     * @throws ResourceNotFoundException if the question is not found.
     */
    @Override
    public QuestionDTO getQuestionById(String id) {
        Question q = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        return modelMapper.map(q, QuestionDTO.class);
    }

    /**
     * Retrieves all questions associated with a specific quiz.
     *
     * @param quizId the ID of the quiz.
     * @return a list of questions as QuestionDTO objects.
     * @throws ResourceNotFoundException if no questions are found for the quiz.
     */
    @Override
    public List<QuestionDTO> getAllQuestionByQuizId(String quizId) {
        List<Question> questions = questionRepository.findAllByQuizId(quizId);
        if (questions.isEmpty()) {
            throw new ResourceNotFoundException("No questions found");
        }
        return questions.stream()
                .map(question -> modelMapper.map(question, QuestionDTO.class))
                .collect(Collectors.toList());
    }
}