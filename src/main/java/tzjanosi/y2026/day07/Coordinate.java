package tzjanosi.y2026.day07;

public class Coordinate {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Coordinate shift(Coordinate shift) {
        return new Coordinate(x + shift.x, y + shift.y);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
