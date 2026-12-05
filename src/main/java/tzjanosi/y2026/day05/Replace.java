package tzjanosi.y2026.day05;

public class Replace extends Operation {
    public Replace(int parameter, int parameter2) {
        super("Replace" + parameter + "_" + parameter2, parameter, parameter2);
    }

    @Override
    public int execute(int input) {
        int offset = '0';
        String temp = String.valueOf(input);
        String converted = temp.replace((char) (getParameter() + offset), (char) (getParameter2() + offset));
        return Integer.parseInt(converted);
    }
}
