package aoc.days;

import aoc.Day;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day02 implements Day {
    private final String pattern = "roygbv";

    @Override
    public String part1(List<String> input) {
        int index = 0;
        String instructions = input.getFirst();

        int distance = 0;
        for (char c : instructions.toCharArray()) {
            int destination = pattern.indexOf(c);
            distance += destination - index;
            if (destination <= index) {
                distance += pattern.length();
            }
            index = destination;
        }

        return "" + distance;
    }

    @Override
    public String part2(List<String> input) {
        String instructionOrdering = "rvbgyo";
        String instructions = input.getFirst();

        Map<String, Integer> instructionCounts = new HashMap<>();
        List.of(instructions.split("")).forEach(c -> instructionCounts.put(c, instructionCounts.getOrDefault(c, 0) + 1));

        int distance = 0;
        int index = 0;
        for (char c : instructionOrdering.toCharArray()) {
            String destinationLetter = String.format("%c", c);

            if (!instructionCounts.containsKey(destinationLetter)) {
                continue;
            }

            int destination = pattern.indexOf(c);
            distance += destination - index;
            if (destination <= index) {
                distance += pattern.length();
            }
            distance += pattern.length() * (instructionCounts.get(destinationLetter) - 1);

            instructionCounts.remove(destinationLetter);
            index = destination;
        }

        return "" + distance;
    }
}
