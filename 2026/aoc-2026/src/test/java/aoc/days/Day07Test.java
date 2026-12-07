package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.util.Input;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day07Test {

    private static final List<String> EXAMPLE = Input.lines("""
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """);

    private final Day07 day = new Day07();

    @Test
    void part1Example() {
        assertEquals("10185,13797", day.part1(EXAMPLE));
    }

    @Test
    @Disabled("Fill in the example input and expected answer, then remove this line")
    void part2Example() {
        assertEquals("TODO", day.part2(EXAMPLE));
    }
}
