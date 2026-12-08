package tzjanosi.y2026.day07;

import java.util.ArrayList;
import java.util.List;

public class Service {
    private List<Location> locations = new ArrayList<>();

    public Service(List<String> input) {
        processInput(input);
    }

    public String findShovelPosition() {
        Location shovel = findLocation("SHOVEL");
        shovel.calculatePosition();
        return shovel.getCoordinatesAsString();
    }

    private Location findOrCreateLocation(String name) {
        if (!doesExist(name)) {
            Location location = new Location(name);
            locations.add(location);
        }
        return findLocation(name);
    }

    private boolean doesExist(String name) {
        return locations.stream()
                .anyMatch(l -> l.getName().equals(name));
    }

    private Location findLocation(String name) {
        return locations.stream()
                .filter(l -> l.getName().equals(name))
                .findAny()
                .orElseThrow(() -> new IllegalStateException("No location found with name: " + name));
    }

    private void processInput(List<String> input) {
        for (int i = 0; i < input.size(); i++) {
            processLine(input.get(i));
        }
    }

    private void processLine(String line) {
        String[] parts = line.split(" is ");
        Location location = findOrCreateLocation(parts[0]);
        if (parts[1].contains("at ")) {
            Coordinate position = processDirectPosition(parts[1]);
            location.setPosition(position);
        } else {
            RuleToCalculate rule;
            if (parts[1].contains("between ")) {
                rule = processBetween(parts[1]);
            } else {
                rule = processRelativePosition(parts[1]);
            }
            location.setRule(rule);
        }
    }

    private RuleToCalculate processRelativePosition(String input) {
        String[] parts = input.split(" from ");
        Coordinate shift = convertStringToCoordinate(parts[0]);
        RuleToCalculate output = new RuleToCalculate("relative");
        output.setShift(shift);
        output.addArgument(findOrCreateLocation(parts[1]));
        return output;
    }


    private RuleToCalculate processBetween(String input) {
        RuleToCalculate output = new RuleToCalculate("between");
        String[] arguments = input.substring(8).split(" and ");
        output.addArgument(findOrCreateLocation(arguments[0]));
        output.addArgument(findOrCreateLocation(arguments[1]));
        return output;
    }

    private Coordinate processDirectPosition(String input) {
        return convertStringToCoordinate(input.substring(3));
    }

    private Coordinate convertStringToCoordinate(String input) {
        String[] numbers = input.split(",");
        return new Coordinate(Integer.parseInt(numbers[0]), Integer.parseInt(numbers[1]));
    }
}
