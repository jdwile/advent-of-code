package aoc.days;

import aoc.Day;
import org.paukov.combinatorics3.Generator;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day05 implements Day {
    final String INSTRUCTION_PATTERNS = "[^\\s\\[\\]]+";
    final String APPEND = "^\\d$";
    final String MULTIPLY = "^\\*\\d$";
    final String DIVIDE = "^\\/\\d$";
    final String REPLACE = "^(\\d+)\\->(\\d+)$";
    final String OCT = "oct";
    final String BACKSPACE = "bksp";

    @Override
    public String part1(List<String> input) {
        List<String> instructions = parseInstructions(input);
        Map<Integer, List<String>> resultMap = new HashMap<>();

        for (int count = 1; count <= 3; count++) {
            List<List<String>> possibleInstructions = Generator.combination(instructions)
                    .multi(count)
                    .stream()
                    .map(combination -> Generator.permutation(combination).simple().stream().toList())
                    .flatMap(List::stream)
                    .toList();

            for (List<String> instructionSet : possibleInstructions) {
                int n = 0;
                for (String instruction : instructionSet) {
                    n = evaluateInstruction(n, instruction);
                }
                if (!resultMap.containsKey(n)) {
                    resultMap.put(n, instructionSet);
                }
            }
        }

        return "" + resultMap.keySet().stream().reduce(Integer::sum).orElse(0);
    }

    Set<Integer> values = new HashSet<>();

    @Override
    public String part2(List<String> input) {
        List<String> instructions = parseInstructions(input);

        populateAllPossibleValues(0, instructions, 9999);

        return "" + values.stream().reduce(Integer::sum).orElse(0);
    }

    private void populateAllPossibleValues(int n, List<String> instructions, int MAX) {
        if (values.contains(n)) return;
        values.add(n);

        for (String instruction : instructions) {
            int next = evaluateInstruction(n, instruction);
            if (next > MAX) continue;

            populateAllPossibleValues(next, instructions, MAX);
        }
    }

    private List<String> parseInstructions(List<String> input) {
        List<String> instructions = new ArrayList<>();
        Matcher m = Pattern.compile(INSTRUCTION_PATTERNS).matcher(input.getFirst());
        while (m.find()) {
            instructions.add(m.group(0));
        }
        return instructions;
    }

    private int evaluateInstruction(int n, String instruction) {
        if (instruction.matches(APPEND)) {
            return n * 10 + Integer.parseInt(instruction);
        } else if (instruction.matches(MULTIPLY)) {
            return n * Integer.parseInt(instruction.substring(1));
        } else if (instruction.matches(DIVIDE)) {
            return n / Integer.parseInt(instruction.substring(1));
        } else if (instruction.matches(REPLACE)) {
            List<String> operands = List.of(instruction.split("->"));
            return Integer.parseInt(("" + n).replaceAll(operands.get(0), operands.get(1)));
        } else if (instruction.matches(OCT)) {
            return Integer.parseInt(Integer.toOctalString(n));
        } else if (instruction.matches(BACKSPACE)) {
            return n / 10;
        }
        return 0;
    }
}
