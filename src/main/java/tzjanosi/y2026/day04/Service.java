package tzjanosi.y2026.day04;

import java.util.*;

public class Service {
    private List<String> barcodes;

    public Service(List<String> input) {
        this.barcodes = input;
    }

    public int minNumberOfInstructionsForGiantBarcode() {
        String giantBarcode = mergeBarcodes();
        return minNumberOfInstructionsForABarcode(giantBarcode);
    }

    private String mergeBarcodes() {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < barcodes.size(); i++) {
            sb.append(barcodes.get(i));
        }
        return sb.toString();
    }

    public int minNumberOfInstructions() {
        int output = 0;
        for (int i = 0; i < barcodes.size(); i++) {
            output += minNumberOfInstructionsForABarcode(barcodes.get(i));
        }
        return output;
    }

    private int minNumberOfInstructionsForABarcode(String barcode) {
        int originalLength = barcode.length();
        for (int i = 1; i <= originalLength - 1; i++) {
            if (isValidInstructions(barcode, i)) {
                return i;
            }
        }
        return originalLength;
    }

    private boolean isValidInstructions(String barcode, int patternLength) {
        char[] pattern = createPattern(barcode, patternLength);
        for (int i = 0; i < barcode.length(); i++) {
            char actualColor = barcode.charAt(i);
            char requiredColor = pattern[i % patternLength];
            if (requiredColor != '?' && actualColor != '?' && requiredColor != actualColor) {
                return false;
            }
            if (requiredColor == '?' && actualColor != '?') {
                pattern[i % patternLength] = actualColor;
            }
        }
        return true;
    }


    private char[] createPattern(String barcode, int patternLength) {
        return barcode.substring(0, patternLength).toCharArray();
    }
}
