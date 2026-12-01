import org.junit.jupiter.params.ParameterizedTest;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {
    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "186276"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/1/input", expected = "silver.cache")
    })
    void part1(Stream<String> input, String expected) {
        var map = new TreeMap<Integer, Integer>();
        input.map(i -> Integer.parseInt(i)).forEach(a -> {
            var old = map.getOrDefault(a, 0);
            map.put(a, old + 1);
        });

        var sortedEntryList = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList();


        var result = sortedEntryList.stream().skip(Math.max(0, sortedEntryList.size() - 3)).mapToInt(e -> e.getKey()).reduce(1, (a, b) -> a * b);
        assertEquals(Integer.parseInt(expected), result);
    }

    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "193050"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/1/input", expected = "gold.cache")
    })
    void part2(Stream<String> input, String expected) {
        var map = new TreeMap<Integer, Integer>();
        input.map(i -> Integer.parseInt(i)).forEach(a -> {
            var old = map.getOrDefault(a, 0);
            map.put(a, old + 1);
        });

        var sortedEntryList = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList();


        var result = IntStream.range(0, 3).map(i -> sortedEntryList.get(i).getKey()).reduce(1, (a, b) -> a * b);
        assertEquals(Integer.parseInt(expected), result);
    }
}
