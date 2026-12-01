import org.junit.jupiter.params.ParameterizedTest;

import java.util.stream.Stream;

class Day12Test {
    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "3"),
            /**@AocInputMapping(input = "https://adventofcode.com/2026/day/12/input", expected = "silver.cache")**/
    })
    void part1(Stream<String> input, String expected) {
    }

    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "6"),
            /**@AocInputMapping(input = "https://adventofcode.com/2026/day/12/input", expected = "gold.cache")**/
    })
    void part2(Stream<String> input, String expected) {
    }
}
