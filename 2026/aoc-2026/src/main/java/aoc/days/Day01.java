package aoc.days;

import aoc.Day;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 implements Day {

    @Override
    public String part1(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();
        input.forEach(id -> counts.put(id, counts.getOrDefault(id, 0) + 1));

        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .reduce(1, Math::multiplyExact)
                .toString();
    }

    @Override
    public String part2(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();
        input.forEach(id -> counts.put(id, counts.getOrDefault(id, 0) + 1));

        return counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .reduce(1, Math::multiplyExact)
                .toString();
    }
}
