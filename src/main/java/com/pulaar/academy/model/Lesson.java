package com.pulaar.academy.model;

import java.util.List;

public record Lesson(
        int id,
        String title,
        LanguageLevel level,
        String objective,
        List<String> vocabulary,
        List<String> dialogue,
        String cultureNote) {
}
