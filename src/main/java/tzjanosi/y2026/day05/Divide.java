package tzjanosi.y2026.day05;

public class Divide extends Operation {
    public Divide(int parameter) {
        super(parameter, 0);
    }

    @Override
    public int execute(int input) {
        return input / getParameter();
    }
}
