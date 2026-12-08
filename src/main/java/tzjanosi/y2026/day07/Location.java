package tzjanosi.y2026.day07;

public class Location {
    private String name;
    private Coordinate position;
    private RuleToCalculate rule;

    public Location(String name) {
        this.name = name;
    }

    public Location(String name, Coordinate position) {
        this(name);
        this.position = position;
    }

    public void calculatePosition() {
        if (!isKnown()) {
            position = rule.execute();
        }
    }

    public boolean isKnown() {
        return position != null;
    }

    public String getCoordinatesAsString() {
        return position.getX() + "," + position.getY();
    }

    public void setRule(RuleToCalculate rule) {
        this.rule = rule;
    }

    public void setPosition(Coordinate position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public Coordinate getPosition() {
        return position;
    }

    public RuleToCalculate getRule() {
        return rule;
    }

    @Override
    public String toString() {
        return "Location{" +
                "name='" + name + '\'' +
                ", position=" + position +
                ", rule=" + rule +
                '}';
    }
}
