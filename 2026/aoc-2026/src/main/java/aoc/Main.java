package aoc;

import aoc.util.Input;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Runs puzzle days against the real input in {@code inputs/dayNN.txt}.
 *
 * <pre>
 *   (no args)   run the highest-numbered day that exists
 *   all         run every day that exists
 *   1 3 12      run the listed days
 * </pre>
 */
public final class Main {

    private static final int MAX_DAY = 25;

    private Main() {
    }

    public static void main(String[] args) {
        List<Integer> days;
        try {
            days = resolveDays(args);
        } catch (NumberFormatException e) {
            System.err.println("Expected day numbers (e.g. 1 3 12) or 'all', got: " + String.join(" ", args));
            return;
        }

        if (days.isEmpty()) {
            System.out.println("No Day classes found in aoc.days yet.");
            System.out.println("Create one with: mvn compile exec:java -Dexec.mainClass=aoc.tools.NewDay \"-Dexec.args=1\"");
            return;
        }

        for (int day : days) {
            runDay(day);
        }
    }

    private static List<Integer> resolveDays(String[] args) {
        List<Integer> existing = new ArrayList<>();
        for (int d = 1; d <= MAX_DAY; d++) {
            if (findDay(d) != null) {
                existing.add(d);
            }
        }

        if (args.length == 0) {
            return existing.isEmpty() ? existing : List.of(existing.get(existing.size() - 1));
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("all")) {
            return existing;
        }
        List<Integer> requested = new ArrayList<>();
        for (String arg : args) {
            requested.add(Integer.parseInt(arg.trim()));
        }
        return requested;
    }

    private static Class<?> findDay(int day) {
        try {
            return Class.forName(String.format("aoc.days.Day%02d", day));
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    private static void runDay(int number) {
        System.out.printf("Day %02d%n", number);

        Class<?> cls = findDay(number);
        if (cls == null) {
            System.out.printf("  no class aoc.days.Day%02d (generate it with NewDay)%n", number);
            return;
        }

        Day day;
        try {
            day = (Day) cls.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException | ClassCastException e) {
            System.out.println("  could not create day: " + e);
            return;
        }

        List<String> input;
        try {
            if (!Files.exists(Input.pathFor(number))) {
                System.out.println("  missing input file: " + Input.pathFor(number).toAbsolutePath());
                return;
            }
            input = Input.readDay(number);
        } catch (IOException e) {
            System.out.println("  could not read input: " + e.getMessage());
            return;
        }

        timed("Part 1", () -> day.part1(input));
        timed("Part 2", () -> day.part2(input));
    }

    private static void timed(String label, Supplier<String> part) {
        long start = System.nanoTime();
        try {
            String answer = part.get();
            double ms = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("  %s: %s  (%.2f ms)%n", label, answer, ms);
        } catch (RuntimeException e) {
            System.out.printf("  %s: failed with %s%n", label, e);
        }
    }
}
