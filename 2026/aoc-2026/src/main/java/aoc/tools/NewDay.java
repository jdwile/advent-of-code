package aoc.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates the class, test and input placeholder for one or more days.
 *
 * <pre>
 *   NewDay 1        -> Day01, Day01Test, inputs/day01.txt
 *   NewDay 1-12     -> days 1 through 12
 *   NewDay 2 5 7    -> several days
 * </pre>
 * <p>
 * Existing files are never overwritten.
 */
public final class NewDay {

    private static final String DAY_TEMPLATE = """
            package aoc.days;
            
            import aoc.Day;
            import java.util.List;
            
            public class Day{{NN}} implements Day {
            
                @Override
                public String part1(List<String> input) {
                    return "TODO";
                }
            
                @Override
                public String part2(List<String> input) {
                    return "TODO";
                }
            }
            """;

    private static final String TEST_TEMPLATE = """
            package aoc.days;
            
            import static org.junit.jupiter.api.Assertions.assertEquals;
            
            import aoc.util.Input;
            import java.util.List;
            import org.junit.jupiter.api.Disabled;
            import org.junit.jupiter.api.Test;
            
            class Day{{NN}}Test {
            
                private static final List<String> EXAMPLE = Input.lines(\"""
                        TODO paste the example input from the puzzle here
                        \""");
            
                private final Day{{NN}} day = new Day{{NN}}();
            
                @Test
                @Disabled("Fill in the example input and expected answer, then remove this line")
                void part1Example() {
                    assertEquals("TODO", day.part1(EXAMPLE));
                }
            
                @Test
                @Disabled("Fill in the example input and expected answer, then remove this line")
                void part2Example() {
                    assertEquals("TODO", day.part2(EXAMPLE));
                }
            }
            """;

    private NewDay() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Usage: NewDay <day> [<day> ...]   (e.g. 1, 1-12, 2 5 7)");
            return;
        }

        Path root = Path.of(System.getProperty("user.dir"));
        List<Integer> days = new ArrayList<>();
        for (String arg : args) {
            days.addAll(parse(arg));
        }
        for (int day : days) {
            create(root, day);
        }
    }

    private static List<Integer> parse(String arg) {
        String[] parts = arg.trim().split("-");
        int from = Integer.parseInt(parts[0].trim());
        int to = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : from;
        List<Integer> days = new ArrayList<>();
        for (int d = from; d <= to; d++) {
            days.add(d);
        }
        return days;
    }

    private static void create(Path root, int day) throws IOException {
        String nn = String.format("%02d", day);
        writeIfAbsent(root.resolve("src/main/java/aoc/days/Day" + nn + ".java"), DAY_TEMPLATE.replace("{{NN}}", nn));
        writeIfAbsent(root.resolve("src/test/java/aoc/days/Day" + nn + "Test.java"), TEST_TEMPLATE.replace("{{NN}}", nn));
        writeIfAbsent(root.resolve("inputs/day" + nn + ".txt"), "");
    }

    private static void writeIfAbsent(Path file, String content) throws IOException {
        if (Files.exists(file)) {
            System.out.println("exists, skipped: " + root(file));
            return;
        }
        Files.createDirectories(file.getParent());
        Files.writeString(file, content);
        System.out.println("created: " + root(file));
    }

    private static String root(Path file) {
        Path cwd = Path.of(System.getProperty("user.dir"));
        return cwd.relativize(file).toString();
    }
}
