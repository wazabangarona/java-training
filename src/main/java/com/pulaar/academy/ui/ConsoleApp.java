package com.pulaar.academy.ui;

import com.pulaar.academy.model.LanguageLevel;
import com.pulaar.academy.model.Lesson;
import com.pulaar.academy.model.UserProfile;
import com.pulaar.academy.service.LearningContentService;
import com.pulaar.academy.service.ProfilePersistenceService;
import com.pulaar.academy.service.RecommendationEngine;
import com.pulaar.academy.service.StudySessionService;

import java.nio.file.Path;
import java.util.Scanner;

public class ConsoleApp {
    private final LearningContentService contentService = new LearningContentService();
    private final RecommendationEngine recommendationEngine = new RecommendationEngine();
    private final StudySessionService sessionService = new StudySessionService();

    public void run() {
        System.out.println("=== Pulaar Mastery Lab (Java Edition) ===");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Votre nom d'utilisateur: ");
        String username = scanner.nextLine().trim();
        LanguageLevel selectedLevel = chooseLevel(scanner);

        ProfilePersistenceService persistenceService = new ProfilePersistenceService(
                Path.of("data", username + "-profile.txt"));
        UserProfile profile = persistenceService.loadOrCreate(username, selectedLevel);

        boolean running = true;
        while (running) {
            System.out.println("\n1) Recommandation intelligente");
            System.out.println("2) Choisir une leçon par ID");
            System.out.println("3) Voir mon profil");
            System.out.println("4) Quitter");
            System.out.print("Choix: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> launchRecommendedLesson(profile, scanner);
                case "2" -> launchLessonById(profile, scanner);
                case "3" -> System.out.println(profile);
                case "4" -> {
                    persistenceService.save(profile);
                    System.out.println("Profil sauvegardé. A jarama !");
                    running = false;
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void launchRecommendedLesson(UserProfile profile, Scanner scanner) {
        Lesson lesson = recommendationEngine.recommendNextLesson(profile, contentService.allLessons());
        sessionService.displayLesson(lesson);
        sessionService.runQuiz(profile, lesson, contentService.quizForLesson(lesson.id()), scanner);
    }

    private void launchLessonById(UserProfile profile, Scanner scanner) {
        System.out.print("ID de leçon (1-3): ");
        try {
            int lessonId = Integer.parseInt(scanner.nextLine());
            Lesson lesson = contentService.lessonById(lessonId);
            sessionService.displayLesson(lesson);
            sessionService.runQuiz(profile, lesson, contentService.quizForLesson(lesson.id()), scanner);
        } catch (Exception e) {
            System.out.println("Impossible d'ouvrir cette leçon.");
        }
    }

    private LanguageLevel chooseLevel(Scanner scanner) {
        while (true) {
            System.out.println("Choisissez un niveau: 1) BEGINNER 2) INTERMEDIATE 3) ADVANCED");
            System.out.print("Niveau: ");
            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    return LanguageLevel.BEGINNER;
                }
                case "2" -> {
                    return LanguageLevel.INTERMEDIATE;
                }
                case "3" -> {
                    return LanguageLevel.ADVANCED;
                }
                default -> System.out.println("Entrée invalide.");
            }
        }
    }
}
