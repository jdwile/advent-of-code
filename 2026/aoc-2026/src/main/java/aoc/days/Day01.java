package aoc.days;

import aoc.Day;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 implements Day {

    @Override
    public String part1(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();

        input.forEach(id -> counts.put(id, counts.getOrDefault(id, 0) + 1));

        List<Integer> topThreeCommonIds = counts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .toList();

        return "" + (topThreeCommonIds.get(0) * topThreeCommonIds.get(1) * topThreeCommonIds.get(2));
    }

    @Override
    public String part2(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();

        input.forEach(id -> counts.put(id, counts.getOrDefault(id, 0) + 1));

        List<Integer> topThreeUncommonIds = counts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .toList();

        return "" + (topThreeUncommonIds.get(0) * topThreeUncommonIds.get(1) * topThreeUncommonIds.get(2));
    }
}
