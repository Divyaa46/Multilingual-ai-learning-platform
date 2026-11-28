package com.learningplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearningPlatformApplication {

    public static void main(String[] args) {
        String username = System.getenv("DB_USERNAME");
        String source = "DB_USERNAME";

        if (username == null || username.isBlank()) {
            username = System.getenv("SPRING_DATASOURCE_USERNAME");
            source = "SPRING_DATASOURCE_USERNAME";
        }

        if (username == null) {
            username = "";
        }

        String trimmedUser = username.trim().replaceAll("^[\"']|[\"']$", "");
        int dotIndex = trimmedUser.indexOf('.');

        System.out.println("=== DB USERNAME DIAGNOSTIC ===");
        System.out.println("Variable: " + source);
        System.out.println("Username is set: " + !trimmedUser.isBlank());
        System.out.println("Contains dot (prefix.user): " + (dotIndex > 0));
        System.out.println("Prefix length: " + (dotIndex > 0 ? dotIndex : 0));
        System.out.println("Ends with .root: " + trimmedUser.endsWith(".root"));
        System.out.println("Has extra spaces: " + (!username.equals(username.trim())));
        if (!trimmedUser.isBlank() && dotIndex <= 0) {
            System.out.println("WARNING: TiDB Cloud Serverless requires a username format of <prefix>.<user> (e.g. xxxxx.root). Connecting as bare '" + trimmedUser + "' will fail with 'Missing user name prefix'.");
        }
        System.out.println("=== END DIAGNOSTIC ===");

        SpringApplication.run(LearningPlatformApplication.class, args);
    }
}