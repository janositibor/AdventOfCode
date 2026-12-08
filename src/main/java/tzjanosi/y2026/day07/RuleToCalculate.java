package tzjanosi.y2026.day07;

import java.util.ArrayList;
import java.util.List;

public class RuleToCalculate {
    private String type;
    private Coordinate shift;
    private List<Location> arguments = new ArrayList<>();

    public RuleToCalculate(String type) {
        this.type = type;
    }

    public void addArgument(Location argument) {
        arguments.add(argument);
    }

    public void setShift(Coordinate shift) {
        this.shift = shift;
    }

    public Coordinate execute() {
        arguments.stream().forEach(Location::calculatePosition);
        switch (type) {
            case "relative":
                return arguments.get(0).getPosition().shift(shift);
            case "between":
                Coordinate p1 = arguments.get(0).getPosition();
                Coordinate p2 = arguments.get(1).getPosition();
                return new Coordinate((p1.getX() + p2.getX()) / 2, (p1.getY() + p2.getY()) / 2);
            default:
                throw new IllegalArgumentException("Unknown operand: " + type);
        }
    }

    @Override
    public String toString() {
        return "RuleToCalculate{" +
                "type='" + type + '\'' +
                ", shift=" + shift +
                ", arguments=" + arguments +
                '}';
    }
}
