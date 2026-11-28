package com.learningplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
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

        int dotIndex = username.indexOf('.');

        System.out.println("=== DB USERNAME DIAGNOSTIC ===");
        System.out.println("Variable: " + source);
        System.out.println("Username is set: " + !username.isBlank());
        System.out.println("Contains dot: " + (dotIndex > 0));
        System.out.println("Prefix length: " + (dotIndex > 0 ? dotIndex : 0));
        System.out.println("Ends with .root: " + username.endsWith(".root"));
        System.out.println("Has extra spaces: " +
                (!username.equals(username.trim())));
        System.out.println("=== END DIAGNOSTIC ===");

        SpringApplication.run(
                LearningPlatformApplication.class, args);
    }
}