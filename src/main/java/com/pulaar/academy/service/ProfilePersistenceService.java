package com.pulaar.academy.service;

import com.pulaar.academy.model.LanguageLevel;
import com.pulaar.academy.model.UserProfile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ProfilePersistenceService {
    private final Path storagePath;

    public ProfilePersistenceService(Path storagePath) {
        this.storagePath = storagePath;
    }

    public void save(UserProfile profile) {
        List<String> lines = List.of(
                "username=" + profile.username(),
                "totalPoints=" + profile.totalPoints(),
                "streak=" + profile.streak(),
                "preferredLevel=" + profile.preferredLevel(),
                "scores=" + profile.allScores());

        try {
            Files.createDirectories(storagePath.getParent());
            Files.write(storagePath, lines);
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de sauvegarder le profil", e);
        }
    }

    public UserProfile loadOrCreate(String username, LanguageLevel level) {
        if (!Files.exists(storagePath)) {
            return new UserProfile(username, level);
        }

        try {
            List<String> lines = Files.readAllLines(storagePath);
            String savedUser = extract(lines, "username", username);
            LanguageLevel savedLevel = LanguageLevel.valueOf(extract(lines, "preferredLevel", level.name()));
            return new UserProfile(savedUser, savedLevel);
        } catch (Exception e) {
            return new UserProfile(username, level);
        }
    }

    private String extract(List<String> lines, String key, String defaultValue) {
        return lines.stream()
                .filter(line -> line.startsWith(key + "="))
                .map(line -> line.substring((key + "=").length()))
                .findFirst()
                .orElse(defaultValue);
    }
}
