package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.util.Input;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day04Test {

    private static final List<String> EXAMPLE = Input.lines("""
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """);
    private static final List<String> EXAMPLE_2 = Input.lines("""
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
            """);

    private final Day04 day = new Day04();

    @Test
    void part1Example() {
        assertEquals("16", day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals("16", day.part2(EXAMPLE_2));
    }
}
