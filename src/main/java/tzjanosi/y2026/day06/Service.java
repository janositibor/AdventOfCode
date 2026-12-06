package tzjanosi.y2026.day06;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Service {
    private Map<Integer, Set<Integer>> connections = new ConcurrentHashMap<>();

    public Service(List<String> input) {
        processInput(input);
    }

    public int findMiddle() {
        while (connections.keySet().size() > 1) {
            removePeripheralPoints();
        }
        return connections.keySet().stream().findAny().orElseThrow(() -> new IllegalStateException("Empty List!"));
    }

    private void removePeripheralPoints() {
        List<Integer> pointsToRemove = connections.entrySet().stream()
                .filter(e -> e.getValue().size() < 4)
                .map(Map.Entry::getKey)
                .toList();
        for (int i = 0; i < pointsToRemove.size(); i++) {
            removeSinglePoint(pointsToRemove.get(i));
        }
    }

    private void removeSinglePoint(Integer pointToRemove) {
        connections.remove(pointToRemove);
        connections.values().stream()
                .filter(s -> s.contains(pointToRemove))
                .forEach(s -> s.remove(pointToRemove));
    }

    private void processInput(List<String> input) {
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            processLine(line);
        }
    }

    private void processLine(String line) {
        String[] parts = line.split("-");
        int hub = Integer.parseInt(parts[0]);
        String[] neighbours = parts[1].split(",");
        for (int i = 0; i < neighbours.length; i++) {
            int neighbour = Integer.parseInt(neighbours[i]);
            addConnection(hub, neighbour);
        }
    }

    private void addConnection(int hub, int neighbour) {
        addOneWayConnection(hub, neighbour);
        addOneWayConnection(neighbour, hub);
    }

    private void addOneWayConnection(int hub, int neighbour) {
        if (!connections.containsKey(hub)) {
            connections.put(hub, new HashSet<>());
        }
        connections.get(hub).add(neighbour);
    }


}
