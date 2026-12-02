package aoc.days;

import aoc.util.Input;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {

    private static final List<String> EXAMPLE = Input.lines("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """);

    private final Day01 day = new Day01();

    @Test
    void part1Example() {
        assertEquals("186276", day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals("193050", day.part2(EXAMPLE));
    }
}
