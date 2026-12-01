package tzjanosi.y2026.day01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Service {
    private List<Integer> numbers = new ArrayList<>();

    public Service(List<String> input) {
        processInput(input);
    }

    public long productOfThreeLeastFrequentNumbers() {
        Map<Integer, Long> frequencies = numbers.stream()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        return frequencies.entrySet().stream()
                .sorted(Comparator.comparingLong(Map.Entry<Integer, Long>::getValue))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (d1, d2) -> d1 * d2);
    }

    public long productOfThreeMostFrequentNumbers() {
        Map<Integer, Long> frequencies = numbers.stream()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        return frequencies.entrySet().stream()
                .sorted(Comparator.comparingLong(Map.Entry<Integer, Long>::getValue).reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (d1, d2) -> d1 * d2);
    }

    private void processInput(List<String> input) {
        numbers = input.stream().map(Integer::valueOf).toList();
    }
}
