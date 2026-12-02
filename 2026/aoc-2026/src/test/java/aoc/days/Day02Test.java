package aoc.days;

import aoc.util.Input;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {
	private final Day02 day = new Day02();

	@Test
	void part1Example() {
		assertEquals("11", day.part1(Input.lines("roygbv")));
		assertEquals("30", day.part1(Input.lines("vbgyor")));
		assertEquals("35", day.part1(Input.lines("vvvvvv")));
		assertEquals("16", day.part1(Input.lines("obbvb")));
	}

	@Test
	void part2Example() {
		assertEquals("32", day.part2(Input.lines("rybryb")));
		assertEquals("33", day.part2(Input.lines("vrvbvg")));
		assertEquals("55", day.part2(Input.lines("groovyyoyo")));
		assertEquals("103", day.part2(Input.lines("roygbvroygbvroygbv")));
	}
}
