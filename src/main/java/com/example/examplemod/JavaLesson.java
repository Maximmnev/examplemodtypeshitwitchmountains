package com.example.examplemod;

// Subtopic: Java records and immutable data carriers. Each JavaLesson object
// stores one catalog example, its Java snippet, and its Minecraft counterpart.
public record JavaLesson(
        int sectionNumber,
        int lessonNumber,
        String sectionTitle,
        String subtopic,
        String javaExample,
        String minecraftExample
) {
    // Give every lesson stack a stable, readable name in the creative inventory.
    public String cardTitle() {
        return String.format("%02d.%02d %s", sectionNumber, lessonNumber, subtopic);
    }
}
