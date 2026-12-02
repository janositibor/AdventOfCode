package tzjanosi.y2026.day02;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Service {
    private Map<Character, Integer> positions = new ConcurrentHashMap<>();
    private String map;
    private int actualIndex;
    private Set<Character> charactersPresent = new HashSet<>();

    public Service(String map) {
        this.map = map;
        createCharactersPresent();
        createPositions();
    }

    private void createCharactersPresent() {
        Stream<Character> characterStream = map.chars()
                .mapToObj(c -> (char) c);
        charactersPresent = characterStream.collect(Collectors.toSet());
    }

    public int maxAvailableDistance() {
        int min = charactersPresent.stream()
                .filter(c -> c != 'r')
                .mapToInt(positions::get)
                .min()
                .orElseThrow(() -> new IllegalStateException("Empty characterPresent Set!"));
        return map.length() * (positions.size()) - (positions.size() - min);
    }

    public int findTotalDistance() {
        int totalDistance = 0;
        for (int i = 0; i < map.length(); i++) {
            totalDistance += distanceToNext(map.charAt(i));
        }
        return totalDistance;
    }

    private int distanceToNext(char nextMark) {
        int nextPosition = positions.get(nextMark);
        int step = nextPosition - actualIndex;
        if (nextPosition <= actualIndex) {
            step += positions.size();
        }
        actualIndex = nextPosition;
        return step;
    }

    private void createPositions() {
        positions.put('r', 0);
        positions.put('o', 1);
        positions.put('y', 2);
        positions.put('g', 3);
        positions.put('b', 4);
        positions.put('v', 5);
    }
}
