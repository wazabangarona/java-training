package com.pulaar.academy.model;

import java.util.HashMap;
import java.util.Map;

public class UserProfile {
    private final String username;
    private int totalPoints;
    private int streak;
    private LanguageLevel preferredLevel;
    private final Map<Integer, Integer> lessonScores = new HashMap<>();

    public UserProfile(String username, LanguageLevel preferredLevel) {
        this.username = username;
        this.preferredLevel = preferredLevel;
    }

    public String username() {
        return username;
    }

    public int totalPoints() {
        return totalPoints;
    }

    public int streak() {
        return streak;
    }

    public LanguageLevel preferredLevel() {
        return preferredLevel;
    }

    public void setPreferredLevel(LanguageLevel preferredLevel) {
        this.preferredLevel = preferredLevel;
    }

    public void addQuizResult(int lessonId, int score) {
        lessonScores.put(lessonId, score);
        totalPoints += score * 10;
        streak = score >= 70 ? streak + 1 : 0;
    }

    public int lessonScore(int lessonId) {
        return lessonScores.getOrDefault(lessonId, 0);
    }

    public Map<Integer, Integer> allScores() {
        return Map.copyOf(lessonScores);
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "username='" + username + '\'' +
                ", totalPoints=" + totalPoints +
                ", streak=" + streak +
                ", preferredLevel=" + preferredLevel +
                ", lessonsCompleted=" + lessonScores.size() +
                '}';
    }
}
