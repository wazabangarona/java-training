package com.pulaar.academy.service;

import com.pulaar.academy.model.LanguageLevel;
import com.pulaar.academy.model.Lesson;
import com.pulaar.academy.model.QuizQuestion;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearningContentService {
    private final List<Lesson> lessons;
    private final Map<Integer, List<QuizQuestion>> quizzes;

    public LearningContentService() {
        lessons = List.of(
                new Lesson(
                        1,
                        "Noddirgol e Jam",
                        LanguageLevel.BEGINNER,
                        "Saluer et répondre en Pulaar dans des situations quotidiennes.",
                        List.of("Jam tan", "A jarama", "No mbadda?"),
                        List.of("A: Jam tan!", "B: Jam walla?", "A: Jam tan, a jarama!"),
                        "Les salutations sont centrales dans la culture peule, même avant d'entrer dans un sujet."),
                new Lesson(
                        2,
                        "Golle e Ñaamdu",
                        LanguageLevel.INTERMEDIATE,
                        "Parler de travail, d'activités et de repas en utilisant des structures temporelles.",
                        List.of("Mi yahi golle", "Ñaamdu", "Wakati"),
                        List.of("A: Ko honno no golle?", "B: Golle ɗum ɓuri toowde, kono mi jarama."),
                        "Le partage des repas est un moment social fort, souvent accompagné de récits."),
                new Lesson(
                        3,
                        "Histoire e Daande", 
                        LanguageLevel.ADVANCED,
                        "Raconter une histoire longue avec nuances, connecteurs et références culturelles.",
                        List.of("Daande", "Lewru", "Sifaaɗi"),
                        List.of("A: Mi faami daande ndee...", "B: Haa, hollu min ɗum e sifaaɗi maa!"),
                        "Le récit oral est un pilier de transmission intergénérationnelle.")
        );

        quizzes = Map.of(
                1, List.of(
                        new QuizQuestion("Comment dit-on 'merci' ?", List.of("A jarama", "No mbadda", "Lewru"), 0,
                                "'A jarama' exprime la gratitude."),
                        new QuizQuestion("'Jam tan' signifie...", List.of("Je vais au travail", "Tout va bien", "Bonsoir"), 1,
                                "C'est une réponse de bien-être courante.")),
                2, List.of(
                        new QuizQuestion("'Wakati' renvoie à...", List.of("Le temps", "Le repas", "Le village"), 0,
                                "Le mot est utilisé pour parler d'heure et de moment."),
                        new QuizQuestion("'Mi yahi golle' veut dire...", List.of("Je mange", "Je vais au travail", "Je dors"), 1,
                                "La phrase est liée à l'activité professionnelle.")),
                3, List.of(
                        new QuizQuestion("'Daande' dans cette leçon désigne...", List.of("Une histoire/récit", "Un repas", "Une saison"), 0,
                                "Ici, on travaille la narration avancée."),
                        new QuizQuestion("Quel élément soutient la transmission culturelle ?", List.of("Les récits oraux", "Les emails", "Les slogans"), 0,
                                "Les récits oraux structurent la mémoire collective."))
        );
    }

    public List<Lesson> lessonsByLevel(LanguageLevel level) {
        return lessons.stream().filter(lesson -> lesson.level() == level).collect(Collectors.toList());
    }

    public List<Lesson> allLessons() {
        return lessons;
    }

    public Lesson lessonById(int id) {
        return lessons.stream().filter(lesson -> lesson.id() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Leçon introuvable: " + id));
    }

    public List<QuizQuestion> quizForLesson(int lessonId) {
        return quizzes.getOrDefault(lessonId, List.of());
    }
}
