package com.quiz.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Document(collection = "quizzes")
@Setter
@Getter
@RequiredArgsConstructor
public class Quiz {
	@Id
	private String id;
	private String title;
	private String createdByUserId;
	private List<String> questionIds;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	public Quiz(String title, String createdByUserId, List<String> questionIds, LocalDateTime startTime, LocalDateTime endTime) {
	    this.title = title;
	    this.createdByUserId = createdByUserId;
	    this.questionIds = questionIds;
	    this.startTime = startTime;
	    this.endTime = endTime;
	}

}
