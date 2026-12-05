package tzjanosi.y2026.day05;

public class BackSpace extends Operation {
    public BackSpace() {
        super("BackSpace", 0, 0);
    }

    @Override
    public int execute(int input) {
        return input / 10;
    }
}
