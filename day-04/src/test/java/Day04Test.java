import org.junit.jupiter.params.ParameterizedTest;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day04Test {
    List<Character> COLORS = List.of('r', 'o', 'y', 'g', 'b', 'v');


    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "16"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/4/input", expected = "silver.cache")
    })
    void part1(Stream<String> input, String expected) {
        var result = input.mapToInt(this::findMinimumSeq).sum();

        assertEquals(Integer.parseInt(expected), result);
    }

    int findMinimumSeq(String s) {
        for (int i = 1; i < s.length(); i++) {
            var sequences = generateSeq(i, s.length());
            if (checkSequences(s, sequences)) {
                return i;
            }
        }
        return s.length();
    }

    private boolean checkSequences(String s, Set<String> seq) {
        return seq.stream().anyMatch(m -> {
            var all = IntStream.range(0, s.length()).allMatch(i -> {
                if (s.charAt(i) == '?')
                    return true;
                return s.charAt(i) == m.charAt(i);
            });
            return all;
        });
    }

    private Set<String> generateSeq(int digits, int length) {
        var max = Integer.parseInt("5".repeat(digits), 6);
        var seq = IntStream.range(0, max + 1).mapToObj(n -> {
                    var str = ("0".repeat(digits) + Integer.toString(n, 6)).substring(Integer.toString(n, 6).length());
                    for (int i = 0; i < COLORS.size(); i++) {
                        str = str.replace(("" + i).charAt(0), COLORS.get(i));
                    }
                    var repeats = (length / str.length()) + 1;

                    return str.repeat(repeats).substring(0, length);
                }
        ).collect(Collectors.toSet());


        return seq;
    }

    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "2_test.txt", expected = "16"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/4/input", expected = "gold.cache")
    })
    void part2(Stream<String> input, String expected) {
        var target = input.collect(Collectors.joining());
        var min = findMinimumSeqGold(target);


        assertEquals(Integer.parseInt(expected), min);
    }

    int findMinimumSeqGold(String input) {
        for (int i = 1; i < input.length(); i++) {
            var goldSeq = generateGoldSeq(input, i);
            if (goldSeq == null) {
                continue;
            }

            if (checkSequences(input, Set.of(goldSeq))) {
                return i;
            }
        }
        return 1;
    }

    private String generateGoldSeq(String input, int lenght) {
        var pattern = input.substring(0, lenght);
        pattern = pattern.repeat(input.length() / lenght + 1);

        var goldSeq = new StringBuffer();
        var good = true;
        for (int i = 0; i < input.length() && good; i++) {
            if (input.charAt(i) == '?') {
                goldSeq.append(pattern.charAt(i));
            } else if (input.charAt(i) == pattern.charAt(i) || pattern.charAt(i) == '?') {
                goldSeq.append(input.charAt(i));
            } else {
                System.out.println("=".repeat(20));
                System.out.println(lenght);
                System.out.println(input);
                System.out.println(pattern);
                System.out.println(" ".repeat(i) + "^");
                good = false;
            }
        }
        if (!good) {
            return null;
        }
        return goldSeq.toString();
    }
}
