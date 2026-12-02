package aoc.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Helpers for loading and splitting puzzle input.
 */
public final class Input {

    private Input() {
    }

    /**
     * Location of the real puzzle input for a day: {@code inputs/dayNN.txt} (override dir with -Daoc.inputs).
     */
    public static Path pathFor(int day) {
        return Path.of(System.getProperty("aoc.inputs", "inputs"), String.format("day%02d.txt", day));
    }

    /**
     * Reads the real puzzle input for a day.
     */
    public static List<String> readDay(int day) throws IOException {
        return Files.readAllLines(pathFor(day));
    }

    /**
     * Splits a text block into lines (handy for example inputs in tests). Trailing blank lines are dropped.
     */
    public static List<String> lines(String text) {
        return text.stripTrailing().lines().toList();
    }

    /**
     * Splits input into groups separated by blank lines.
     */
    public static List<List<String>> groups(List<String> lines) {
        List<List<String>> groups = new ArrayList<>();
        List<String> current = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank()) {
                if (!current.isEmpty()) {
                    groups.add(current);
                    current = new ArrayList<>();
                }
            } else {
                current.add(line);
            }
        }
        if (!current.isEmpty()) {
            groups.add(current);
        }
        return groups;
    }
}
