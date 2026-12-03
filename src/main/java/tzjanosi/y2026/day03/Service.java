package tzjanosi.y2026.day03;

import java.util.ArrayList;
import java.util.List;

public class Service {
    private List<List<Integer>> treeLines = new ArrayList<>();

    public Service(List<String> input) {
        processInput(input);
    }

    public int countSquares() {
        int output = 0;
        for (int i = 0; i < treeLines.size() - 1; i++) {
            for (int j = 0; j < treeLines.get(i).size() - 1; j++) {
                output += countSquaresFrom(j, i);
            }
        }
        return output;
    }

    private int countSquaresFrom(int xIndex, int y) {
        int x = treeLines.get(y).get(xIndex);
        int output = 0;
        for (int i = xIndex + 1; i < treeLines.get(y).size(); i++) {
            int anotherX = treeLines.get(y).get(i);
            List<Integer> positionToCheck = List.of(x, anotherX);
            int anotherY = y + anotherX - x;
            if (anotherY < treeLines.size() && treeLines.get(anotherY).containsAll(positionToCheck)) {
                output++;
            }
        }
        return output;
    }


    private void processInput(List<String> input) {
        for (int i = 0; i < input.size(); i++) {
            processLine(input.get(i));
        }
    }

    private void processLine(String line) {
        List<Integer> treesInALine = new ArrayList<>();
        int index = line.indexOf('#');
        while (index > -1) {
            treesInALine.add(index);
            index = line.indexOf('#', index + 1);
        }
        treeLines.add(treesInALine);
    }
}
