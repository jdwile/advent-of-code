package aoc.days;

import aoc.util.Input;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day05Test {

    private static final List<String> EXAMPLE = Input.lines("""
            [9] [*9] [/2] [1->9] [oct] [bksp]
            """);

    private final Day05 day = new Day05();

    @Test
    void part1Example() {
        assertEquals("4268", day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals("35332647", day.part2(EXAMPLE));
    }
}
