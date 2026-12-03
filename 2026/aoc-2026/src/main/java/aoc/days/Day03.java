package aoc.days;

import aoc.Day;
import aoc.util.Input;
import aoc.util.Pair;

import java.util.*;

public class Day03 implements Day {

    @Override
    public String part1(List<String> input) {
        Map<Pair<Integer, Integer>, Character> grid = Input.generateGrid(input, Optional.of('#'));
        int MAX_X = input.getFirst().length();

        int squareCount = 0;

        for (Pair<Integer, Integer> leftCorner : grid.keySet()) {
            int y = leftCorner.getSecond();
            for (int x = leftCorner.getFirst(); x <= MAX_X; x++) {
                Pair<Integer, Integer> rightCorner = Pair.from(x, y);
                if (rightCorner.equals(leftCorner)) continue;
                if (!grid.containsKey(rightCorner)) continue;

                int dx = x - leftCorner.getFirst();
                Pair<Integer, Integer> bottomLeftCorner = Pair.from(x - dx, y + dx);
                Pair<Integer, Integer> bottomRightCorner = Pair.from(x, y + dx);

                if (!grid.containsKey(bottomLeftCorner)) continue;
                if (!grid.containsKey(bottomRightCorner)) continue;

                squareCount += 1;
            }
        }

        return "" + squareCount;
    }

    @Override
    public String part2(List<String> input) {
        Map<Pair<Integer, Integer>, Character> grid = Input.generateGrid(input, Optional.of('#'));
        int MAX_X = input.getFirst().length();
        int MAX_Y = input.size();

        Set<Set<Pair<Integer, Integer>>> squareSet = new HashSet<>();

        for (Pair<Integer, Integer> leftCorner : grid.keySet()) {
            for (int x = leftCorner.getFirst(); x <= MAX_X; x++) {
                for (int y = leftCorner.getSecond(); y <= MAX_Y; y++) {
                    Pair<Integer, Integer> rightCorner = Pair.from(x, y);
                    if (rightCorner.equals(leftCorner)) continue;
                    if (!grid.containsKey(rightCorner)) continue;

                    int dx = x - leftCorner.getFirst();
                    int dy = y - leftCorner.getSecond();
                    Pair<Integer, Integer> bottomLeftCorner = Pair.from(leftCorner.getFirst() - dy, leftCorner.getSecond() + dx);
                    Pair<Integer, Integer> bottomRightCorner = Pair.from(rightCorner.getFirst() - dy, rightCorner.getSecond() + dx);

                    if (bottomRightCorner.equals(bottomLeftCorner)) continue;
                    if (!grid.containsKey(bottomLeftCorner)) continue;
                    if (!grid.containsKey(bottomRightCorner)) continue;

                    Set<Pair<Integer, Integer>> cornerSet = new HashSet<>(Set.of(leftCorner, rightCorner, bottomLeftCorner, bottomRightCorner));
                    squareSet.add(cornerSet);
                }
            }
        }

        return "" + squareSet.size();
    }
}
