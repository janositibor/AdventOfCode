package tzjanosi.y2019.day14;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Service {
    private List<Reaction> reactions = new ArrayList<>();
    private Map<String, Integer> cost = new ConcurrentHashMap<>();
    private Map<String, Integer> waste = new ConcurrentHashMap<>();

    public Service(List<String> input) {
        processInput(input);
    }

    public int calculateCost() {
        cost.put("FUEL", 1);
        do {
            recycle();
            substitute();
//            printState();
        }
        while (cost.size() > 1);
        return cost.get("ORE");
    }

    private void recycle() {
        if (!waste.isEmpty()) {
            String elementToRecycle = findElementToRecycle();
//            System.out.println("Recycle: "+elementToRecycle);
            while (!"".equals(elementToRecycle)) {
                recycleElement(elementToRecycle);
                elementToRecycle = findElementToRecycle();
//                System.out.println("Recycle: "+elementToRecycle);
            }
        }
    }

    private void recycleElement(String elementToRecycle) {
//        System.out.println(waste.get(elementToRecycle));
//        System.out.println(cost.get(elementToRecycle));
        int amountToDecrease = Math.min(waste.get(elementToRecycle), cost.get(elementToRecycle));
        reduceElement(waste, elementToRecycle, amountToDecrease);
        reduceElement(cost, elementToRecycle, amountToDecrease);
    }

    private void reduceElement(Map<String, Integer> actualMap, String elementToReduce, int amountToDecrease) {
        int newValue = actualMap.get(elementToReduce) - amountToDecrease;
        if (newValue == 0) {
            actualMap.remove(elementToReduce);
        } else {
            actualMap.put(elementToReduce, newValue);
        }
    }

    private String findElementToRecycle() {
        for (String element : waste.keySet()) {
            if (cost.keySet().contains(element)) {
                return element;
            }
        }
        return "";
    }

    private void substitute() {
        String elementToSubstitute = cost.keySet().stream()
                .filter(s -> !"ORE".equals(s))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("We have only ORE in the cost map!"));
        Reaction reaction = findReactionToElement(elementToSubstitute);
        applyReaction(reaction);

    }

    private void applyReaction(Reaction reaction) {
        String elementToSubstitute = reaction.getProductName();
        int producedQuantity = reaction.getProduct().get(elementToSubstitute);
        int requiredQuantity = cost.get(elementToSubstitute);
        int multiplicator = (requiredQuantity + producedQuantity - 1) / producedQuantity;
        int wasteAmount = (multiplicator * producedQuantity) - requiredQuantity;
        if (wasteAmount > 0) {
            waste.put(elementToSubstitute, wasteAmount);
        }
        cost.remove(elementToSubstitute);
        addComponentsToCost(reaction, multiplicator);
    }

    private void addComponentsToCost(Reaction reaction, int multiplicator) {
        for (Map.Entry<String, Integer> entry : reaction.getComponents().entrySet()) {
            addComponentToCost(entry.getKey(), multiplicator * entry.getValue());
        }
    }

    private void addComponentToCost(String elementToAdd, int amountToIncreaseWith) {
        if (!cost.keySet().contains(elementToAdd)) {
            cost.put(elementToAdd, 0);
        }
        cost.put(elementToAdd, cost.get(elementToAdd) + amountToIncreaseWith);
    }

    private Reaction findReactionToElement(String elementToProduce) {
        return reactions.stream()
                .filter(r -> r.getProductName().equals(elementToProduce))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No reaction was found to produce: " + elementToProduce));
    }

    private void processInput(List<String> input) {
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            processLine(line);
        }
    }

    private void processLine(String line) {
        String[] parts = line.split(" => ");
        String ingrediaentsAsString = parts[0];
        String productAsString = parts[1];

        Map<String, Integer> ingredients = pocessComponents(ingrediaentsAsString);
        Map<String, Integer> product = pocessComponents(productAsString);
        reactions.add(new Reaction(ingredients, product));
    }

    private Map<String, Integer> pocessComponents(String inputString) {
        Map<String, Integer> output = new ConcurrentHashMap<>();
        String[] parts = inputString.split(", ");
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            String[] amountOfElement = part.split(" ");
            output.put(amountOfElement[1], Integer.valueOf(amountOfElement[0]));
        }
        return output;
    }

//    private void printState(){
////        System.out.println(reactions);
//        System.out.println("COST:");
//        System.out.println(cost);
//        System.out.println("WASTE:");
//        System.out.println(waste);
//        System.out.println();
//    }
}
