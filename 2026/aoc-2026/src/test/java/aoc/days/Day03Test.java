package aoc.days;

import aoc.util.Input;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day03Test {
    private static final List<String> EXAMPLE_2 = Input.lines("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """);
    private static final List<String> EXAMPLE_3 = Input.lines("""
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """);
    private static final List<String> EXAMPLE_4 = Input.lines("""
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """);
    private static final List<String> EXAMPLE_5 = Input.lines("""
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """);

    private final Day03 day = new Day03();

    @Test
    void part1Example() {
        assertEquals("30", day.part1(Input.lines("""
                #####
                #####
                #####
                #####
                #####
                """)));
        assertEquals("1", day.part1(Input.lines("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """)));
        assertEquals("2", day.part1(Input.lines("""
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
                """)));
        assertEquals("5", day.part1(Input.lines("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """)));
        assertEquals("2", day.part1(Input.lines("""
                .##..
                .##.#
                .....
                #.##.
                ..##.
                """)));
    }

    @Test
    void part2Example() {
        assertEquals("1", day.part2(Input.lines("""
                ..#..
                .....
                #...#
                .....
                ..#..
                """)));
        assertEquals("1", day.part2(Input.lines("""
                .#...
                ....#
                .....
                #....
                ...#.
                """)));
        assertEquals("6", day.part2(Input.lines("""
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """)));
        assertEquals("196", day.part2(Input.lines("""
                #######
                #######
                #######
                #######
                #######
                #######
                #######
                """)));
    }
}
