import org.junit.jupiter.params.ParameterizedTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {
    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "16"),
            @AocInputMapping(input = "test_1.txt", expected = "11"),
            @AocInputMapping(input = "test_2.txt", expected = "30"),
           @AocInputMapping(input = "test_3.txt", expected = "35"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/2/input", expected = "silver.cache")
    })
    void part1(Stream<String> input, String expected) {
        var walk = input.findFirst().get();
        var currentIndex = 0;
        var distance = 0;
        for(int i = 0; i < walk.length(); i++){
            var target = walk.charAt(i);
            var nextIndex = ORDER.indexOf(target, currentIndex+1);
            if(nextIndex == -1) {
                var restDistance = ORDER.length() - currentIndex  ;
                var plusDistance = ORDER.indexOf(target);

                distance += restDistance + plusDistance;
                currentIndex = plusDistance;
            }
            else{
                distance += nextIndex- currentIndex;
                currentIndex = nextIndex;
            }
        }

        assertEquals(Integer.parseInt(expected), distance);
    }

    static final String ORDER = "roygbv";

    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "2_test_1.txt", expected = "32"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/2/input", expected = "gold.cache")
    })
    void part2(Stream<String> input, String expected) {
        var walk = input.findFirst().get();

        var list = new ArrayList();

        walk.chars().mapToObj(i -> (char)i).forEach(list::add);

        var currentIndex = 0;
        var distance = 0;
        for(int i = 0; i < walk.length(); i++) {
            var target = findNextBest(list, currentIndex);

            var nextIndex = ORDER.indexOf(target, currentIndex+1);
            if(nextIndex == -1) {
                var restDistance = ORDER.length() - currentIndex  ;
                var plusDistance = ORDER.indexOf(target);

                distance += restDistance + plusDistance;
                currentIndex = plusDistance;
            }
            else{
                distance += nextIndex- currentIndex;
                currentIndex = nextIndex;
            }
        }

        assertEquals(Integer.parseInt(expected), distance);
    }

    char findNextBest(List<Character> list, int currentIndex){
        var best = list.stream().map(c ->{
            var nextIndex = ORDER.indexOf(c, currentIndex+1);
            if(nextIndex == -1) {
                var restDistance = ORDER.length() - currentIndex  ;
                var plusDistance = ORDER.indexOf(c);
                return new DistanceResult(c, restDistance + plusDistance);
            }
            else {
                return new DistanceResult(c, nextIndex- currentIndex);
            }
        }).sorted(Comparator.comparing(DistanceResult::distance, Comparator.reverseOrder())).findFirst().get();
        list.remove(new Character(best.c));
        return best.c;
    }

    record DistanceResult(char c, int distance){

    }
}
