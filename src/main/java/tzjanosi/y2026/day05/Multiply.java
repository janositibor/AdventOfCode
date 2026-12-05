package tzjanosi.y2026.day05;

public class Multiply extends Operation {
    public Multiply(int parameter) {
        super(parameter, 0);
    }

    @Override
    public int execute(int input) {
        return input * super.getParameter();
    }
}
