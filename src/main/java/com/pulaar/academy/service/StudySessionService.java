package com.pulaar.academy.service;

import com.pulaar.academy.model.Lesson;
import com.pulaar.academy.model.QuizQuestion;
import com.pulaar.academy.model.UserProfile;

import java.util.List;
import java.util.Scanner;

public class StudySessionService {

    public void displayLesson(Lesson lesson) {
        System.out.println("\n=== LEÇON " + lesson.id() + " : " + lesson.title() + " ===");
        System.out.println("Niveau: " + lesson.level());
        System.out.println("Objectif: " + lesson.objective());
        System.out.println("Vocabulaire: " + String.join(", ", lesson.vocabulary()));
        System.out.println("Dialogue:");
        lesson.dialogue().forEach(line -> System.out.println(" - " + line));
        System.out.println("Note culturelle: " + lesson.cultureNote());
    }

    public int runQuiz(UserProfile profile, Lesson lesson, List<QuizQuestion> questions, Scanner scanner) {
        int correct = 0;

        for (QuizQuestion question : questions) {
            System.out.println("\n" + question.prompt());
            for (int i = 0; i < question.choices().size(); i++) {
                System.out.printf("%d) %s%n", i + 1, question.choices().get(i));
            }

            int answer = safeReadAnswer(scanner, question.choices().size());
            if (answer - 1 == question.correctAnswerIndex()) {
                correct++;
                System.out.println("✅ Correct !");
            } else {
                System.out.println("❌ Faux. " + question.explanation());
            }
        }

        int score = questions.isEmpty() ? 0 : (int) (((double) correct / questions.size()) * 100);
        profile.addQuizResult(lesson.id(), score);
        System.out.println("\nScore: " + score + "%");
        return score;
    }

    private int safeReadAnswer(Scanner scanner, int max) {
        while (true) {
            System.out.print("Votre réponse (1-" + max + "): ");
            String raw = scanner.nextLine();
            try {
                int value = Integer.parseInt(raw);
                if (value >= 1 && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Entrée invalide, réessayez.");
        }
    }
}
