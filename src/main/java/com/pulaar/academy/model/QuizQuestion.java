package com.pulaar.academy.model;

import java.util.List;

public record QuizQuestion(
        String prompt,
        List<String> choices,
        int correctAnswerIndex,
        String explanation) {
}
