package tzjanosi.y2026.day05;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Service {
    private List<Operation> operations = new ArrayList<>();
    private Set<Integer> results = new HashSet<>();

    public Service(String input) {
        processInput(input);
//        System.out.println(operations);
    }

    public int calculateSumOfResults() {
        results.add(0);
        findNextGeneration(0, 3);
        return results.stream().mapToInt(Integer::intValue).sum();
    }

    private void findNextGeneration(int actualValue, int stepsRemain) {
//        String outputString="   ".repeat(3-stepsRemain);
        if (stepsRemain > 0) {
            for (Operation operation : operations) {
                int nextValue = operation.execute(actualValue);
//                System.out.println(outputString+operation+"->"+nextValue);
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
