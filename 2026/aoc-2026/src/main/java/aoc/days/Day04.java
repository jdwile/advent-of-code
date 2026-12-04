package aoc.days;

import aoc.Day;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day04 implements Day {

    @Override
    public String part1(List<String> input) {
        int minInstructions = input.stream().map(this::calculateMinInstructions).reduce(Integer::sum).orElse(0);
        return "" + minInstructions;
    }

    @Override
    public String part2(List<String> input) {
        return "" + calculateMinInstructions(String.join("", input));
    }

    private int calculateMinInstructions(String barcode) {
        int minPatternSize = 1;
        boolean patternFound = false;

        while (!patternFound) {
            ArrayList<String> pattern = new ArrayList<>(List.of(barcode.substring(0, minPatternSize).split("")));
            patternFound = true;

            for (int i = 0; i < barcode.length(); i++) {
                String curPattern = pattern.get(i % pattern.size());
                String curBarcode = barcode.substring(i, i + 1);

                if (!curBarcode.equals("?")) {
                    if (curPattern.equals("?")) {
                        pattern.set(i % pattern.size(), curBarcode);
                        continue;
                    }

                    if (!curPattern.equals(curBarcode)) {
                        patternFound = false;
                        minPatternSize++;
                        break;
                    }
                }
            }
        }

        return minPatternSize;
    }
}
