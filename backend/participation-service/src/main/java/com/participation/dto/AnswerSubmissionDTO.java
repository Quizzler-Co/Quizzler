package com.participation.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AnswerSubmissionDTO {
    private String questionId;
    private String selectedOption;
}

