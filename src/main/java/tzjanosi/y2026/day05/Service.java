package tzjanosi.y2026.day05;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Service {
    private List<Operation> operations = new ArrayList<>();
    private Set<Integer> results = new HashSet<>();
    private Map<Integer, List<String>> alreadyDone = new ConcurrentHashMap<>();

    public Service(String input) {
        processInput(input);
    }

    public long calculateSumOfAllResults() {
        results.add(0);
        findNextGenerationWithoutLimit(0);
        return results.stream().mapToLong(Integer::longValue).sum();
    }

    private void findNextGenerationWithoutLimit(int actualValue) {
        for (Operation operation : operations) {
            if (alreadyDone.keySet().contains(actualValue) && alreadyDone.get(actualValue).contains(operation.getType())) {
                return;
            }
            insertValuesIntoAlreadyDone(actualValue, operation.getType());
            int nextValue = operation.execute(actualValue);
            if (nextValue <= 9999) {
                results.add(nextValue);
                findNextGenerationWithoutLimit(nextValue);
            }
        }
    }

    private void insertValuesIntoAlreadyDone(int inputNumber, String operation) {
        if (!alreadyDone.keySet().contains(inputNumber)) {
            alreadyDone.put(inputNumber, new ArrayList<>());
        }
        alreadyDone.get(inputNumber).add(operation);
    }

    public int calculateSumOfResults() {
        results.add(0);
        findNextGeneration(0, 3);
        return results.stream().mapToInt(Integer::intValue).sum();
    }

    private void findNextGeneration(int actualValue, int stepsRemain) {
        if (stepsRemain > 0) {
            for (Operation operation : operations) {
                int nextValue = operation.execute(actualValue);
                results.add(nextValue);
                findNextGeneration(nextValue, stepsRemain - 1);
            }
        }
    }

    private void processInput(String input) {
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String info = matcher.group(1);
            Operation operation = processInfo(info);
            operations.add(operation);
        }
    }

    private Operation processInfo(String info) {
        if ("oct".equals(info)) {
            return new Octal();
        }
        if ("bksp".equals(info)) {
            return new BackSpace();
        }
        if (info.contains("->")) {
            return createReplaceOperation(info);
        }
        if (info.contains("/") || info.contains("*")) {
            return createMultiplicationOrDivisionOperation(info);
        }
        return new Append(Integer.parseInt(info));
    }


    private Operation createMultiplicationOrDivisionOperation(String info) {
        int parameter = Integer.parseInt(info.substring(1));
        return info.charAt(0) == '*' ? new Multiply(parameter) : new Divide(parameter);
    }

    private Operation createReplaceOperation(String info) {
        String[] parametersAsString = info.split("->");
        return new Replace(Integer.parseInt(parametersAsString[0]), Integer.parseInt(parametersAsString[1]));
    }
}
