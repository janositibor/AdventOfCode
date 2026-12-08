package tzjanosi.y2026.day06;

public class Node {
    private int place;
    private int distance;

    public Node(int place, int distance) {
        this.place = place;
        this.distance = distance;
    }

    public int getPlace() {
        return place;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return "Node{" +
                "place=" + place +
                ", distance=" + distance +
                '}';
    }
}
