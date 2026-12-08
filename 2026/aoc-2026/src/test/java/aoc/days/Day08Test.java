package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.util.Input;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day08Test {

    private static final List<String> EXAMPLE = Input.lines("""
            Seed: abcde
            Password start: 60
            Password length: 8
            """);

    private final Day08 day = new Day08();

    @Test
    void part1Example() {
        assertEquals("dceacbed", day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals("edebcaac", day.part2(EXAMPLE));
    }
}
