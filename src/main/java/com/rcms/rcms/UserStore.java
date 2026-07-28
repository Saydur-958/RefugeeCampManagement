package com.rcms.rcms;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserStore {

    private static final Path DATA_DIR = Paths.get("E:\\OPP Project Files\\Store");
    private static final Path USERS_FILE = DATA_DIR.resolve("users.txt");
    private static final Map<String, User> USERS = new HashMap<>();

    static {
        loadUsers();
    }

    private static void loadUsers() {
        try {
            Files.createDirectories(DATA_DIR);

            if (!Files.exists(USERS_FILE)) {
                Files.createFile(USERS_FILE);
                return;
            }

            List<String> lines = Files.readAllLines(USERS_FILE, StandardCharsets.UTF_8);

            for (String line : lines) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|", -1);
                if (parts.length == 5) {
                    String fullName = parts[0];
                    String email = parts[1];
                    String username = parts[2];
                    String password = parts[3];
                    String role = parts[4];

                    USERS.put(username.toLowerCase(), new User(fullName, email, username, password, role));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean register(User user) {
        String key = user.getUsername().toLowerCase();

        if (USERS.containsKey(key)) {
            return false;
        }

        USERS.put(key, user);

        try (BufferedWriter writer = Files.newBufferedWriter(
                USERS_FILE,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            String line = safe(user.getFullName()) + "|"
                    + safe(user.getEmail()) + "|"
                    + safe(user.getUsername()) + "|"
                    + safe(user.getPassword()) + "|"
                    + safe(user.getRole());

            writer.write(line);
            writer.newLine();
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            USERS.remove(key);
            return false;
        }
    }

    public static boolean login(String username, String password, String role) {
        User user = USERS.get(username.toLowerCase());
        return user != null
                && user.getPassword().equals(password)
                && user.getRole().equalsIgnoreCase(role);
    }

    public static boolean exists(String username) {
        return USERS.containsKey(username.toLowerCase());
    }

    private static String safe(String text) {
        if (text == null) return "";
        return text.replace("|", "/").replace("\n", " ").trim();
    }
}