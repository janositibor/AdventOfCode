package tzjanosi.y2026.day02;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Service {
    private Map<Character, Integer> positions = new ConcurrentHashMap<>();
    private String map;
    private int actualIndex;

    public Service(String map) {
        this.map = map;
        createPositions();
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
