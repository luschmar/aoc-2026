import org.junit.jupiter.params.ParameterizedTest;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day03Test {
    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test_1.txt", expected = "1"),
            @AocInputMapping(input = "test_2.txt", expected = "1"),
            @AocInputMapping(input = "test_3.txt", expected = "1"),
            @AocInputMapping(input = "test_4.txt", expected = "1"),
            @AocInputMapping(input = "test_5.txt", expected = "2"),
            @AocInputMapping(input = "test_6.txt", expected = "2"),
            @AocInputMapping(input = "test_7.txt", expected = "2"),
            @AocInputMapping(input = "test_8.txt", expected = "2"),
            @AocInputMapping(input = "test_9.txt", expected = "5"),
            @AocInputMapping(input = "test_10.txt", expected = "30"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/3/input", expected = "silver.cache")
    })
    void part1(Stream<String> input, String expected) {
        var s = input.toList();
        var totalSquares = 0;
        for (int x = 0; x < s.get(0).length(); x++) {
            for (int y = 0; y < s.size(); y++) {
                if (s.get(y).charAt(x) == '#') {
                    totalSquares += countSquares(s, x, y);
                }
            }
        }

        assertEquals(Integer.parseInt(expected), totalSquares);
    }

    private int countSquares(List<String> s, int x, int y) {
        int count = 0;
        //upper right check
        for (var x2 = x + 1; x2 < s.get(0).length(); x2++) {
            if (s.get(y).charAt(x2) == '#') {
                int distance = x2 - x;
                if (checkCoordinates(s, x, y + distance) &&
                        checkCoordinates(s, x2, y + distance)) {
                    count++;
                }
            }
        }

        return count;
    }

    boolean checkCoordinates(List<String> s, int x, int y) {
        return x >= 0 &&
                y >= 0 &&
                s.get(0).length() > x &&
                s.size() > y &&
                s.get(y).charAt(x) == '#';
    }

    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "2_test_1.txt", expected = "1"),
            @AocInputMapping(input = "2_test_2.txt", expected = "1"),
            @AocInputMapping(input = "2_test_3.txt", expected = "1"),
            @AocInputMapping(input = "2_test_4.txt", expected = "1"),
            @AocInputMapping(input = "2_test_5.txt", expected = "6"),
            @AocInputMapping(input = "2_test_6.txt", expected = "6"),
            @AocInputMapping(input = "2_test_7.txt", expected = "5"),
            @AocInputMapping(input = "2_test_8.txt", expected = "196"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/3/input", expected = "gold.cache")
    })
    void part2(Stream<String> input, String expected) {
        var s = input.toList();
        var totalSquares = 0;
        for (int x = 0; x < s.get(0).length(); x++) {
            for (int y = 0; y < s.size(); y++) {
                if (s.get(y).charAt(x) == '#') {
                    totalSquares += countSquares_2(s, x, y);
                }
            }
        }

        assertEquals(Integer.parseInt(expected), totalSquares);
    }


    private int countSquares_2(List<String> s, int x, int y) {
        int count = 0;
        //upper right check
        for (var x2 = x + 1; x2 < s.get(0).length(); x2++) {
            for (var y2 = y; y2 >= 0; y2--)
                if (s.get(y2).charAt(x2) == '#') {
                    int distanceY = x2 - x;
                    int distanceX = y2 - y;
                    if (checkCoordinates(s, x2 - distanceX, y2 + distanceY) &&
                            checkCoordinates(s, x - distanceX, y + distanceY)) {
                        count++;
                    }
                }
        }

        return count;
    }
}
