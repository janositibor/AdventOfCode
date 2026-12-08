package tzjanosi.y2026.day06;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Service {
    private Set<Bulb> bulbs = new HashSet<>();
    private int linearSize;
    private Set<Bulb> transformedGrid;

    public Service(List<String> input) {
        processInput(input);
    }

    public String findCoordinate(boolean testData) {
        buildGridCoordinates();
        transformGrid(testData);
        return findTargetCoordinate(testData);
    }

    private String findTargetCoordinate(boolean testData) {
        int target = testData ? 7 : 2026;
        Bulb bulb = findBulb(target, true);
        return bulb.getPosition().getX() + "," + bulb.getPosition().getY();

    }

    private void transformGrid(boolean testData) {
        initTransformGrid();
        int index = 1;
        while (quality(testData) > 0 && index <= 7) {
            trasform(index, testData);
            index++;
        }
    }

    private void trasform(int parameter, boolean testData) {
        transformedGrid.stream().forEach(b -> b.getPosition().transform(parameter));
        Coordinate requiredShift = calculateShift(testData);
        transformedGrid.stream().forEach(b -> b.shiftPosition(requiredShift));
    }

    private Coordinate calculateShift(boolean testData) {
        Map<Integer, Coordinate> target = new ConcurrentHashMap<>();
        if (testData) {
            target.put(3, new Coordinate(12, 20));
        } else {
            target.put(3, new Coordinate(56, 35));
        }

        Bulb bulb = findBulb(3, true);
        Coordinate actualPosition = bulb.getPosition();

        return new Coordinate(target.get(3).getX() - actualPosition.getX(), target.get(3).getY() - actualPosition.getY());
    }

    private int quality(boolean testData) {
        Map<Integer, Coordinate> target = new ConcurrentHashMap<>();
        if (testData) {
            target.put(1, new Coordinate(11, 20));
            target.put(2, new Coordinate(10, 22));
        } else {
            target.put(1, new Coordinate(47, 30));
            target.put(2, new Coordinate(29, 59));
        }
        int output = 0;
        for (int i = 1; i <= 2; i++) {
            Bulb bulb = findBulb(i, true);
            output += Math.abs(bulb.distance(target.get(i)));
        }
        return output;

    }

    private void initTransformGrid() {
        transformedGrid = new HashSet<>();
        List<Bulb> bulbList = bulbs.stream().toList();
        for (int i = 0; i < bulbList.size(); i++) {
            Bulb original = bulbList.get(i);
            Bulb copy = new Bulb(original.getName());
            copy.setPosition(new Coordinate(original.getPosition().getX(), original.getPosition().getY()));
            transformedGrid.add(copy);
        }
    }

    private void buildGridCoordinates() {
        Bulb origin = findOrigin();
        origin.setPosition(new Coordinate(0, 0));
        prepareOriginCorner(origin);
        while (numberOfBulbsWithoutPosition() > 0) {
            setCoordinatesInsideTheGrid();
            if (maxX() < linearSize - 1) {
                setCoordinatesAtTheEdgeOfTheGrid();
            }
        }
    }

    private int maxX() {
        return bulbs.stream()
                .filter(b -> (b.getPosition() != null))
                .mapToInt(b -> b.getPosition().getX())
                .max()
                .orElseThrow(() -> new IllegalStateException("No position found"));
    }

    private void setCoordinatesAtTheEdgeOfTheGrid() {
        Bulb lastX = bulbs.stream()
                .filter(b -> (b.getPosition() != null && b.getPosition().getY() == 0))
                .sorted(Comparator.comparing((Bulb b) -> b.getPosition().getX()).reversed())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No last point found in setCoordinatesAtTheEdgeOfTheGrid"));
        Bulb nextX = lastX.getNeighbours().stream()
                .filter(b -> b.getPosition() == null)
                .findAny()
                .orElseThrow(() -> new IllegalStateException("No next point found in setCoordinatesAtTheEdgeOfTheGrid"));
        nextX.setPosition(new Coordinate(lastX.getPosition().getX() + 1, 0));

        Bulb lastY = bulbs.stream()
                .filter(b -> (b.getPosition() != null && b.getPosition().getX() == 0))
                .sorted(Comparator.comparing((Bulb b) -> b.getPosition().getY()).reversed())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No last point found in setCoordinatesAtTheEdgeOfTheGrid"));
        Bulb nextY = lastY.getNeighbours().stream()
                .filter(b -> b.getPosition() == null)
                .findAny()
                .orElseThrow(() -> new IllegalStateException("No next point found in setCoordinatesAtTheEdgeOfTheGrid"));
        nextY.setPosition(new Coordinate(0, lastY.getPosition().getY() + 1));
    }

    private void setCoordinatesInsideTheGrid() {
        List<Bulb> bulbsToUpdate = findInnerBulbsWithTwoKnownNeighbours();
        bulbsToUpdate.stream().forEach(Bulb::updateByTwoNeighbours);
    }

    private List<Bulb> findInnerBulbsWithTwoKnownNeighbours() {
        return bulbs.stream()
                .filter(b -> b.getPosition() == null)
                .filter(b -> b.getNeighbours().stream().filter(innerB -> (innerB.getPosition() != null)).count() == 2)
                .toList();
    }

    private int numberOfBulbsWithoutPosition() {
        return (int) bulbs.stream().filter(b -> b.getPosition() == null).count();
    }

    private void prepareOriginCorner(Bulb origin) {
        List<Bulb> neighbourNames = origin.getNeighbours().stream().toList();
        neighbourNames.get(0).setPosition(new Coordinate(1, 0));
        neighbourNames.get(1).setPosition(new Coordinate(0, 1));
    }

    private Bulb findOrigin() {
        return bulbs.stream()
                .filter(b -> b.numberOfNeighbours() == 2)
                .findAny()
                .orElseThrow(() -> new IllegalStateException("No corner found!"));
    }


    public int findMiddle() {
        while (bulbs.size() > 1) {
            removePeripheralPoints();
        }
        return bulbs.stream().map(Bulb::getName).findAny().orElseThrow(() -> new IllegalStateException("Empty List!"));
    }

    private void removePeripheralPoints() {
        List<Integer> pointsToRemove = bulbs.stream().filter(b -> b.numberOfNeighbours() < 4).map(Bulb::getName).toList();

        for (int i = 0; i < pointsToRemove.size(); i++) {
            removeSinglePoint(pointsToRemove.get(i));
        }
    }

    private void removeSinglePoint(Integer pointToRemove) {
        Bulb bulbToRemove = findBulb(pointToRemove, false);
        Set<Bulb> neighbours = bulbToRemove.getNeighbours();
        bulbs.remove(bulbToRemove);
        for (Bulb neighbour : neighbours) {
            neighbour.removeNeighbour(bulbToRemove);
        }
    }

    private void processInput(List<String> input) {
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            processLine(line);
        }
        linearSize = (int) Math.sqrt(bulbs.size());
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
        Bulb bulbHub;
        Bulb bulbNeighbour;
        if (!doesExistBulb(hub)) {
            bulbHub = new Bulb(hub);
            bulbs.add(bulbHub);
        }
        if (!doesExistBulb(neighbour)) {
            bulbNeighbour = new Bulb(neighbour);
            bulbs.add(bulbNeighbour);
        }
        bulbHub = findBulb(hub, false);
        bulbNeighbour = findBulb(neighbour, false);
        bulbHub.addNeighbour(bulbNeighbour);


    }

    private Bulb findBulb(int name, boolean transformed) {
        Set<Bulb> target = transformed ? transformedGrid : bulbs;
        return target.stream().filter(b -> b.getName() == name).findAny().orElseThrow(() -> new IllegalArgumentException("No bulb found with the name: " + name));
    }

    private boolean doesExistBulb(int name) {
        return bulbs.stream().anyMatch(b -> b.getName() == name);
    }


}
