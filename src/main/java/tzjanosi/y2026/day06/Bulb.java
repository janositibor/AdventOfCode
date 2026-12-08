package tzjanosi.y2026.day06;

import java.util.HashSet;
import java.util.Set;

public class Bulb {
    private int name;
    private Coordinate position;
    private Set<Bulb> neighbours = new HashSet<>();

    public Bulb(int name) {
        this.name = name;
    }

    public void updateByTwoNeighbours() {
        if (neighbours.stream().filter(b -> b.getPosition() != null).count() != 2) {
            throw new IllegalStateException("Number of neighbours with known position differ from 2.");
        }

        int maxX = neighbours.stream()
                .filter(b -> b.getPosition() != null)
                .mapToInt(b -> b.getPosition().getX())
                .max()
                .orElseThrow(() -> new IllegalStateException("No neighbours with known position!"));

        int maxY = neighbours.stream()
                .filter(b -> b.getPosition() != null)
                .mapToInt(b -> b.getPosition().getY())
                .max()
                .orElseThrow(() -> new IllegalStateException("No neighbours with known position!"));

        position = new Coordinate(maxX, maxY);
    }

    public int numberOfNeighbours() {
        return neighbours.size();
    }

    public void addNeighbour(Bulb neighbour) {
        neighbours.add(neighbour);
    }

    public void removeNeighbour(Bulb neighbour) {
        neighbours.remove(neighbour);
    }

    public Set<Bulb> getNeighbours() {
        return neighbours;
    }

    public void shiftPosition(Coordinate position) {
        this.position.shift(position);
    }

    public void setPosition(Coordinate position) {
        this.position = position;
    }

    public Coordinate getPosition() {
        return position;
    }

    public int getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Bulb{" +
                "name=" + name +
                ", position=" + position +
//                ", neighbours=" + neighbours +
                '}';
    }


    public int distance(Coordinate other) {
        return position.distance(other);
    }
}
