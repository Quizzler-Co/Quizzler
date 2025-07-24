package com.leaderboard.service;

import com.leaderboard.DTO.LeaderboardRankDTO;
import com.leaderboard.DTO.LeaderboardRequestDTO;
import com.leaderboard.DTO.LeaderboardResponseDTO;
import com.leaderboard.Entity.Leaderboard;
import com.leaderboard.custom_exception.ResourceNotFoundException;
import com.leaderboard.repository.LeaderboardRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaderboardServiceImpl implements  LeaderboardService {
    private final LeaderboardRepository leaderboardRepository;
    private  final ModelMapper modelMapper;

    @Override
    public LeaderboardResponseDTO submitScore(LeaderboardRequestDTO dto) {
        Optional<Leaderboard> existing = leaderboardRepository.findByUserIdAndQuizId(dto.getUserId(), dto.getQuizId());

        Leaderboard leaderboard = existing.orElse(new Leaderboard());
        leaderboard.setUserId(dto.getUserId());
        leaderboard.setQuizId(dto.getQuizId());
        leaderboard.setScore(dto.getScore());

        leaderboard = leaderboardRepository.save(leaderboard);

        LeaderboardResponseDTO responseDTO = modelMapper.map(leaderboard, LeaderboardResponseDTO.class);
        responseDTO.setUserName("Anonymous"); // placeholder until FeignClient setup
        responseDTO.setRank(0); // optional

        return responseDTO;
    }
    @Override
    public LeaderboardResponseDTO getEntryByUserAndQuiz(String userId, String quizId) {
        Leaderboard leaderboard = leaderboardRepository
                .findByUserIdAndQuizId(userId, quizId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Leaderboard entry not found for userId: " + userId + " and quizId: " + quizId));

        LeaderboardResponseDTO dto = modelMapper.map(leaderboard, LeaderboardResponseDTO.class);
        dto.setUserName("Anonymous"); // Placeholder for now
        dto.setRank(0); // Optional
        return dto;
    }

    @Override
    public List<LeaderboardRankDTO> getLeaderboardForQuiz(String quizId) {
        List<Leaderboard> entries = leaderboardRepository.findByQuizId(quizId);

        if (entries.isEmpty()) {
            throw new ResourceNotFoundException("No leaderboard entries found for quizId: " + quizId);
        }

        entries.sort(Comparator.comparingInt(Leaderboard::getScore).reversed());

        int[] rank = {1};
        return entries.stream()
                .map(entry -> LeaderboardRankDTO.builder()
                        .userName("Anonymous")
                        .score(entry.getScore())
                        .rank(rank[0]++)
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    // Use Cases:
    //User profile page: "Show me all quizzes I've taken and my scores"
    //Admin dashboard: "Get a user's full quiz history"
    public List<LeaderboardResponseDTO> getAllEntriesByUser(String userId) {
        List<Leaderboard> entries = leaderboardRepository.findByUserId(userId);

        if (entries.isEmpty()) {
            throw new ResourceNotFoundException("No leaderboard entries found for userId: " + userId);
        }

        return entries.stream()
                .map(entry -> {
                    LeaderboardResponseDTO dto = modelMapper.map(entry, LeaderboardResponseDTO.class);
                    dto.setUserName("Anonymous");
                    dto.setRank(0);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public void deleteLeaderboardEntry(String leaderboardEntryId) {
        if (!leaderboardRepository.existsById(leaderboardEntryId)) {
            throw new ResourceNotFoundException("Leaderboard entry not found with ID: " + leaderboardEntryId);
        }
        leaderboardRepository.deleteById(leaderboardEntryId);
    }
}




