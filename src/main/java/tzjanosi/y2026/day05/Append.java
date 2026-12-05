package tzjanosi.y2026.day05;

public class Append extends Operation {
    public Append(int parameter) {
        super("Append" + parameter, parameter, 0);
    }

    @Override
    public int execute(int input) {
        return 10 * input + getParameter();
    }

}
