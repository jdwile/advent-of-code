package aoc.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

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

    public static Map<Pair<Integer, Integer>, Character> generateGrid(List<String> lines, Optional<Character> filterChar) {
        Map<Pair<Integer, Integer>, Character> grid = new HashMap<>();
        for (int y = 0; y < lines.size(); y++) {
            for (int x = 0; x < lines.get(y).length(); x++) {
                char cur = lines.get(y).charAt(x);
                if (filterChar.isPresent()) {
                    if (cur == filterChar.get()) {
                        grid.put(Pair.from(y, x), cur);
                    }
                } else {
                    grid.put(Pair.from(y, x), cur);
                }
            }
        }

        return grid;
    }

    public static void printGrid(Map<Pair<Integer, Integer>, Character> grid) {
        int MAX_X = grid.keySet().stream().map(Pair::getFirst).max(Integer::compareTo).get();
        int MAX_Y = grid.keySet().stream().map(Pair::getSecond).max(Integer::compareTo).get();

        for (int y = 0; y <= MAX_Y; y++) {
            StringBuilder line = new StringBuilder();
            for (int x = 0; x <= MAX_X; x++) {
                if (grid.containsKey(Pair.from(x, y))) {
                    line.append(grid.get(Pair.from(x, y)));
                } else {
                    line.append(".");
                }
            }
            System.out.println(line);
        }
    }
}
