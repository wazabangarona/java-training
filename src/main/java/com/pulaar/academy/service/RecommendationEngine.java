package com.pulaar.academy.service;

import com.pulaar.academy.model.LanguageLevel;
import com.pulaar.academy.model.Lesson;
import com.pulaar.academy.model.UserProfile;

import java.util.Comparator;
import java.util.List;

public class RecommendationEngine {

    public Lesson recommendNextLesson(UserProfile profile, List<Lesson> lessons) {
        LanguageLevel targetLevel = adaptLevel(profile);

        return lessons.stream()
                .filter(lesson -> lesson.level() == targetLevel)
                .min(Comparator.<Lesson>comparingInt(lesson -> profile.lessonScore(lesson.id()) > 0 ? 1 : 0)
                        .thenComparingInt(Lesson::id))
                .orElseGet(() -> lessons.stream().min(Comparator.comparingInt(Lesson::id))
                        .orElseThrow(() -> new IllegalStateException("Aucune leçon disponible")));
    }

    private LanguageLevel adaptLevel(UserProfile profile) {
        if (profile.streak() >= 3 && profile.preferredLevel() != LanguageLevel.ADVANCED) {
            return switch (profile.preferredLevel()) {
                case BEGINNER -> LanguageLevel.INTERMEDIATE;
                case INTERMEDIATE -> LanguageLevel.ADVANCED;
                case ADVANCED -> LanguageLevel.ADVANCED;
            };
        }

        if (profile.streak() == 0 && profile.preferredLevel() != LanguageLevel.BEGINNER) {
            return switch (profile.preferredLevel()) {
                case ADVANCED -> LanguageLevel.INTERMEDIATE;
                case INTERMEDIATE -> LanguageLevel.BEGINNER;
                case BEGINNER -> LanguageLevel.BEGINNER;
            };
        }

        return profile.preferredLevel();
    }
}
