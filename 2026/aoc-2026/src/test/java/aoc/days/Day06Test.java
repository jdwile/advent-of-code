package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.util.Input;
import java.util.List;

import aoc.util.Pair;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day06Test {

    private static final List<String> EXAMPLE = Input.lines("""
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """);

    private final Day06 day = new Day06(Pair.from(11, 20), Pair.from(10, 22), Pair.from(12, 20), 7);

    @Test
    void part1Example() {
        assertEquals("6", day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals("12,22", day.part2(EXAMPLE));
    }
}
