package com.participation.controller;

import com.participation.dto.AnswerSubmissionDTO;
import com.participation.dto.CreateParticipationRequestDTO;
import com.participation.dto.ParticipationResponseDTO;
import com.participation.entity.Participation;
import com.participation.service.ParticipationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/participation")
@AllArgsConstructor
public class ParticipationController {
    private final ParticipationService participationService;
    // This class will handle HTTP requests related to participation
    // Endpoints for creating, updating, retrieving, and deleting participations will be defined here

    // Additional endpoints can be added as needed
    @PostMapping
    public ResponseEntity<?> saveParticipation(@RequestBody CreateParticipationRequestDTO participation) {
            return ResponseEntity.ok(participationService.createParticipant(participation));
    }

    @GetMapping("/{participantId}")
    public ResponseEntity<?> getAllParticipations(@PathVariable String participantId) {
        return ResponseEntity.ok(participationService.getParticipationById(participantId));
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getParticipationsByUserId(@PathVariable String userId) {
        List<ParticipationResponseDTO> participations = participationService.getParticipationsByUserId(userId);
        return ResponseEntity.ok(participations);
    }
    @GetMapping("/user/{userId}/quiz/{quizId}")
    public ResponseEntity<?> getParticipationsByUserIdAndQuizId(@PathVariable String userId,@PathVariable String quizId) {
        List<ParticipationResponseDTO> participations = participationService.getParticipationsByQuizIdAndUserId(userId,quizId);
        return ResponseEntity.ok(participations);
    }
    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<?> getParticipationsByQuizId(@PathVariable String quizId) {
        List<ParticipationResponseDTO> participations = participationService.getParticipationsByQuizId(quizId);
        return ResponseEntity.ok(participations);
    }

    @PostMapping("/{participantId}/answers")
    public ResponseEntity<?> submitAnswers(@PathVariable String participantId, @RequestBody AnswerSubmissionDTO answers) {
        // Logic to submit answers for a participation
        return ResponseEntity.ok(participationService.submitAnswers(participantId, answers));
    }

    //this should be called only after Submission
    @GetMapping("/{participationId}/answers")
    public ResponseEntity<?> getAnswersByParticipationId(@PathVariable String participationId) {
        // Logic to retrieve answers for a specific participation
        return ResponseEntity.ok(participationService.getParticpantsAnswers(participationId));
    }
    @PostMapping("/{participantId}/submit")
    public ResponseEntity<?> submitParticipation(@PathVariable String participantId) {
        // Logic to submit the participation
        return ResponseEntity.ok(participationService.submitQuiz(participantId));
    }
    // Delete participation by ID
    @DeleteMapping("/{participationId}")
    public ResponseEntity<?> deleteParticipation(@PathVariable String participationId) {
        participationService.deleteParticipation(participationId);
        return ResponseEntity.noContent().build();
    }



    // List all participations
    @GetMapping
    public ResponseEntity<?> getAllParticipations() {
        List<ParticipationResponseDTO> participations = participationService.getAllParticipations();
        return ResponseEntity.ok(participations);
    }
}
