package tzjanosi.y2026.day06;

public class Coordinate {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void transform(int param) {
        if (param > 7) {
            throw new IllegalArgumentException("param for transform should be less than 8. Actual value: " + param);
        }
        if (param == 4) {
            flipHorizontal();
        } else {
            rotateClockWise90Degree();
        }
    }

    private void rotateClockWise90Degree() {
        int temp = x;
        x = y;
        y = -temp;
    }

    private void flipHorizontal() {
        x = -x;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Coordinate{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    public int distance(Coordinate other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }

    public void shift(Coordinate shift) {
        x += shift.x;
        y += shift.y;
    }
}
