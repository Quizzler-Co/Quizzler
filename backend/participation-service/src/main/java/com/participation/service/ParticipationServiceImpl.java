package com.participation.service;

import com.participation.custom_exception.ResourceAlreadyExistsException;
import com.participation.custom_exception.ResourceNotFoundException;
import com.participation.dto.*;
import com.participation.entity.Answer;
import com.participation.entity.Participation;
import com.participation.repository.ParticipationRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ParticipationServiceImpl implements ParticipationService{
    private final ParticipationRepository participationRepository;
    private final ModelMapper modelMapper;
    private QuizClient quizClient;


    @Override
    public ParticipationResponseDTO getParticipationById(String id) {
        Participation participant=participationRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("particpant not found with id: "+id));
        return modelMapper.map(participant,ParticipationResponseDTO.class);
    }

    @Override
    public String submitAnswers(String participantId, AnswerSubmissionDTO submission) {
        Participation participation = participationRepository.findById(participantId)
                .orElseThrow(() -> new ResourceNotFoundException("Participation not found with id: " + participantId));

        if (participation.isSubmitted()) {
            throw new ResourceAlreadyExistsException("Quiz already submitted for participation with id: " + participantId);
        }

        List<QuestionDTO> questions = quizClient.getQuestionsByQuizId(participation.getQuizId());
        Map<String, String> correctAnswerMap = questions.stream()
                .collect(Collectors.toMap(QuestionDTO::getId, QuestionDTO::getCorrectAnswer));

        int score = 0;

        for (SingleAnswerDTO submittedAnswer : submission.getAnswers()) {
            String correctAnswer = correctAnswerMap.get(submittedAnswer.getQuestionId());
            boolean isCorrect = correctAnswer != null &&
                    correctAnswer.equalsIgnoreCase(submittedAnswer.getSelectedOption());

            Answer answer = Answer.builder()
                    .questionId(submittedAnswer.getQuestionId())
                    .selectedOption(submittedAnswer.getSelectedOption())
                    .isCorrect(isCorrect)
                    .build();

            participation.getAnswers().add(answer);
            if (isCorrect) score++;
        }

        participation.setScore(score);
        participation.setSubmitted(true);
        participationRepository.save(participation);

        return "Quiz submitted successfully. Score: " + score;
    }


    @Override
    public List<AnswerDTO> getParticpantsAnswers(String participantId) {
        Participation participation = participationRepository.findById(participantId)
                .orElseThrow(() -> new ResourceNotFoundException("Participation not found with id: " + participantId));

        if (!participation.isSubmitted()) {
            throw new IllegalStateException("Answers not submitted for participation with id: " + participantId);
        }

        return participation.getAnswers().stream()
                .map(answer -> modelMapper.map(answer, AnswerDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ParticipationResponseDTO> getParticipationsByQuizIdAndUserId(String userId, String quizId) {
        List<Participation> participation = participationRepository.findAllByUserIdAndQuizId(userId, quizId);
        if (participation.isEmpty()) {
            throw new ResourceNotFoundException("No participations found for userId: " + userId + " and quizId: " + quizId);
        }
        return participation.stream()
                .map(part -> modelMapper.map(part, ParticipationResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ParticipationResponseDTO> getParticipationsByUserId(String userId) {
        List<Participation> participation= participationRepository.findAllByUserId(userId);
        if(participation.isEmpty()){
            throw new ResourceNotFoundException("No participations found for userId: " + userId);
        }
        return participation.stream()
                .map(part -> modelMapper.map(part, ParticipationResponseDTO.class))
                .collect(Collectors.toList());
    }



    @Override
    public List<ParticipationResponseDTO> getParticipationsByQuizId(String quizId) {
        List<Participation> participation= participationRepository.findAllByQuizId(quizId);
        if(participation.isEmpty()){
            throw new ResourceNotFoundException("No participations found for quizId: " + quizId);
        }
        return participation.stream()
                .map(part -> modelMapper.map(part, ParticipationResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ParticipationResponseDTO createParticipant(CreateParticipationRequestDTO createParticipationRequestDTO) {
        if(participationRepository.existsByUserIdAndQuizId(createParticipationRequestDTO.getUserId(), createParticipationRequestDTO.getQuizId())) {
            throw new ResourceAlreadyExistsException("Participant already exists for userId: " + createParticipationRequestDTO.getUserId() + " and quizId: " + createParticipationRequestDTO.getQuizId());
        }
        Participation participation = modelMapper.map(createParticipationRequestDTO, Participation.class);
        participation = participationRepository.save(participation);
        return modelMapper.map(participation, ParticipationResponseDTO.class);
    }

    @Override
    public void deleteParticipation(String participationId) {
        Participation participation = participationRepository.findById(participationId)
            .orElseThrow(() -> new ResourceNotFoundException("Participation not found with id: " + participationId));
        participationRepository.delete(participation);
    }

    @Override
    public List<ParticipationResponseDTO> getAllParticipations() {
        List<Participation> participations = participationRepository.findAll();
        if (participations.isEmpty()) {
            throw new ResourceNotFoundException("No participations found");
        }
        return participations.stream()
                .map(part -> modelMapper.map(part, ParticipationResponseDTO.class))
                .collect(Collectors.toList());
    }
}
