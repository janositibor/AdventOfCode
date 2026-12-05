package tzjanosi.y2026.day05;

public class Octal extends Operation {
    public Octal() {
        super(0, 0);
    }

    @Override
    public int execute(int input) {
        String temp = Integer.toString(input, 8);
        return Integer.parseInt(temp);
    }
}
