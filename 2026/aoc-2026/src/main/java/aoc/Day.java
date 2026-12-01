package aoc;

import java.util.List;

/**
 * One Advent of Code puzzle day. Implementations live in {@code aoc.days} and are named
 * {@code Day01}, {@code Day02}, ... so that {@link Main} can find them by name.
 *
 * <p>Answers are returned as strings so a day can return a number or text without fuss
 * (use {@code String.valueOf(...)} for numbers).
 */
public interface Day {

    String part1(List<String> input);

    String part2(List<String> input);
}
