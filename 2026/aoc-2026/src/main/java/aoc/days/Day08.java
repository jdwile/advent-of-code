package aoc.days;

import aoc.Day;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Math.sqrt;

public class Day08 implements Day {

    @Override
    public String part1(List<String> input) {
        String seed = input.get(0).split(": ")[1];
        int passwordStartIndex = Integer.parseInt(input.get(1).split(": ")[1]);
        int passwordLength = Integer.parseInt(input.get(2).split(": ")[1]);

        StringBuilder passwordString = new StringBuilder(seed);
        int i = 1;
        while (passwordString.length() < passwordStartIndex + passwordLength + 1) {
            String next = passwordString.substring(i - 1, i + i - 1);
            passwordString.append(new StringBuilder(next).reverse());
//            System.out.printf("%d: %s\n", i, next);
            i++;
        }

        return passwordString.substring(passwordStartIndex - 1, passwordStartIndex + passwordLength - 1);
    }

    Map<Long, Character> cache = new HashMap<>();

    @Override
    public String part2(List<String> input) {
        String seed = input.get(0).split(": ")[1];
        int passwordStartIndex = Integer.parseInt(input.get(1).split(": ")[1]);
        int passwordLength = Integer.parseInt(input.get(2).split(": ")[1]);
        long BOOST = 0L;//100000000000000L;

        for (int i = 0; i < seed.length(); i++) {
            cache.put((long) i, seed.charAt(i));
        }

        StringBuilder builder = new StringBuilder();

//        int i = 0;
//        while (builder.length() < passwordStartIndex + passwordLength + 1) {
//            builder.append(passwordCharacterAt(i, seed));
////            System.out.printf("%d: %s\n", i, next);
//            i++;
//        }

        for (long i = BOOST + passwordStartIndex + 1; i < BOOST + passwordStartIndex + passwordLength + 1; i++) {
            builder.append(passwordCharacterAt(i, seed));
        }

        return builder.toString();
    }

    private long triangleNumber(long n) {
        return n * (n - 1) / 2;
    }

    private char passwordCharacterAt(long index, String seed) {
        if (cache.containsKey(index)) return cache.get(index);

        long previousLocation = (long)
                Math.ceil((Math.sqrt(8 * (index - seed.length() + 1) + 1) - 1) / 2);

        long previousIndex = 2 * previousLocation - 2 - (index - seed.length() - triangleNumber(previousLocation));

        return passwordCharacterAt(previousIndex, seed);
    }
}
