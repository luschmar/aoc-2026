import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day05Test {
    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "4268"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/5/input", expected = "silver.cache")
    })
    void part1(Stream<String> input, String expected) {
        var config = input.findFirst().get();
        var microwave = new SilverMicrowave(config);

        var base = microwave.buttons.size();
        var pos = Integer.parseInt(Integer.toString(microwave.buttons.size() - 1).repeat(3), base);
        var result = IntStream.rangeClosed(0, pos).mapToObj(i -> String.format("%03d", Integer.parseInt(Integer.toString(i, base)))).mapToInt(s -> {
            var aa = Arrays.stream(s.split("")).map(Integer::parseInt).toList();
            var m = new SilverMicrowave(config);
            m.batchExecute(aa);
            return m.stateToInt();
        }).distinct().sum();

        assertEquals(Integer.parseInt(expected), result);
    }

    @Test
    void testMicrowave() {
        var microwave = new SilverMicrowave("[9] [*9] [/2] [1->9] [oct] [bksp]");
        microwave.batchExecute(List.of(1, 5, 6));

        System.out.println(microwave.state);

    }

    class SilverMicrowave {
        private final List<Operation> buttons = new ArrayList<>();
        String state = "0";

        SilverMicrowave(String input) {
            this.buttons.add(new Noop());
            this.buttons.addAll(Arrays.stream(input.split(" ")).map(s -> s.replace("[", "").replace("]", "")).map(this::parseOperation).toList());
        }

        void batchExecute(List<Integer> input) {
            input.forEach(i -> {
                state = buttons.get(i).execute(state);
            });
        }

        String execute(GoldMicrowave.Operation o) {
            state = o.execute(state);
            return state;
        }

        Integer stateToInt() {
            return Integer.parseInt(state);
        }

        Operation parseOperation(String optString) {
            if (optString.contains("*")) {
                return new Multiply(optString);
            } else if (optString.contains("/")) {
                return new Divide(optString);
            } else if (optString.contains("->")) {
                return new Subst(optString);
            } else if (optString.contains("oct")) {
                return new Oct();
            } else if (optString.contains("bksp")) {
                return new Bksp();
            }
            return new Append(optString);
        }

        interface Operation {
            String execute(String state);
        }

        class Noop implements Operation {
            public String execute(String state) {
                return state;
            }
        }

        class Append implements Operation {
            private final String append;

            Append(String append) {
                this.append = append;
            }

            public String execute(String state) {
                return state + "" + append;
            }
        }

        class Multiply implements Operation {
            private final int multiply;

            Multiply(String a) {
                multiply = Integer.parseInt(a.substring(1));
            }

            public String execute(String state) {
                return Integer.toString(Integer.parseInt(state) * multiply);
            }
        }

        static class Oct implements Operation {
            public String execute(String state) {
                return Integer.toOctalString(Integer.parseInt(state));
            }
        }

        class Divide implements Operation {
            private final int divisor;

            Divide(String a) {
                divisor = Integer.parseInt(a.substring(1));
            }

            public String execute(String state) {
                return Integer.toString(Integer.parseInt(state) / divisor);
            }
        }

        class Subst implements Operation {
            private final String a;
            private final String b;


            Subst(String term) {
                a = term.split("->")[0];
                b = term.split("->")[1];
            }

            public String execute(String state) {
                return state.replace(a, b);
            }
        }

        static class Bksp implements Operation {
            public String execute(String state) {
                if (state.length() <= 1) {
                    return "0";
                }
                return state.substring(0, state.length() - 1);
            }
        }
    }


    @ParameterizedTest
    @ValueSource(strings = {"123", "173"})
    void testOct(String input) {
        var oct = new SilverMicrowave.Oct();

        System.out.println(oct.execute(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "0", "2", "26"})
    void testBksp(String input) {
        var bksp = new SilverMicrowave.Bksp();

        System.out.println(bksp.execute(input));
    }


    @ParameterizedTest
    @AocFileSource(inputs = {
            @AocInputMapping(input = "test.txt", expected = "35332647"),
            @AocInputMapping(input = "https://adventofcode.com/2026/day/5/input", expected = "gold.cache")
    })
    void part2(Stream<String> input, String expected) {
        var config = input.findFirst().get();
        var microwave = new GoldMicrowave(config);
        Set<Integer> discovered = new LinkedHashSet<>();
        discovered.add(0);

        discover(microwave, discovered);

        assertEquals(Integer.parseInt(expected), discovered.stream().mapToInt(Integer::intValue).sum());
    }

    private void discover(GoldMicrowave microwave, Set<Integer> discovered) {
        for (var o : microwave.buttons) {
            var copy = microwave.copy();
            var newValue = Integer.parseInt(copy.doExecute(o));
            if (discovered.add(newValue)) {
                discover(copy, discovered);
            }
        }
    }

    static class GoldMicrowave {
        private final List<Operation> buttons = new ArrayList<>();
        private final String input;
        String state = "0";

        GoldMicrowave(String input) {
            this.input = input;
            this.buttons.add(new Noop());
            this.buttons.addAll(Arrays.stream(input.split(" ")).map(s -> s.replace("[", "").replace("]", "")).map(this::parseOperation).toList());
        }

        void batchExecute(List<Integer> input) {
            input.forEach(i -> {
                state = buttons.get(i).execute(state);
            });
        }

        Integer stateToInt() {
            return Integer.parseInt(state);
        }

        Operation parseOperation(String optString) {
            if (optString.contains("*")) {
                return new Multiply(optString);
            } else if (optString.contains("/")) {
                return new Divide(optString);
            } else if (optString.contains("->")) {
                return new Subst(optString);
            } else if (optString.contains("oct")) {
                return new Oct();
            } else if (optString.contains("bksp")) {
                return new Bksp();
            }
            return new Append(optString);
        }

        public GoldMicrowave copy() {
            var g = new GoldMicrowave(input);
            g.state = state;
            return g;
        }

        public String doExecute(Operation o) {
            state = o.execute(state);
            return state;
        }

        interface Operation {
            String execute(String state);
        }

        class Noop implements Operation {
            public String execute(String state) {
                return state;
            }
        }

        class Append implements Operation {
            private final String append;

            Append(String append) {
                this.append = append;
            }

            public String execute(String state) {
                var stage = Integer.toString(Integer.parseInt(state + "" + append));
                if (stage.length() > 4) {
                    return state;
                }

                return stage;
            }
        }

        class Multiply implements Operation {
            private final int multiply;

            Multiply(String a) {
                multiply = Integer.parseInt(a.substring(1));
            }

            public String execute(String state) {
                var stage = Integer.toString(Integer.parseInt(state) * multiply);
                if (stage.length() > 4) {
                    return state;
                }
                return stage;
            }
        }

        static class Oct implements Operation {
            public String execute(String state) {
                var stage = Integer.toOctalString(Integer.parseInt(state));
                if (stage.length() > 4) {
                    return state;
                }
                return stage;
            }
        }

        static class Divide implements Operation {
            private final int divisor;

            Divide(String a) {
                divisor = Integer.parseInt(a.substring(1));
            }

            public String execute(String state) {
                return Integer.toString(Integer.parseInt(state) / divisor);
            }
        }

        static class Subst implements Operation {
            private final String a;
            private final String b;


            Subst(String term) {
                a = term.split("->")[0];
                b = term.split("->")[1];
            }

            public String execute(String state) {
                return state.replace(a, b);
            }
        }

        static class Bksp implements Operation {
            public String execute(String state) {
                if (state.length() <= 1) {
                    return "0";
                }
                return state.substring(0, state.length() - 1);
            }
        }
    }

    @Test
    void testGoldMicrowave() {
        var microwave = new GoldMicrowave("[9] [*9] [/2] [1->9] [oct] [bksp]");
        microwave.batchExecute(List.of(1, 1, 1, 1, 2));

        System.out.println(microwave.state);

    }

}
