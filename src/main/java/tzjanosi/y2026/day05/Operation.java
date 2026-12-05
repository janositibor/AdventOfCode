package tzjanosi.y2026.day05;

public abstract class Operation {
    private int parameter;
    private int parameter2;
    private String type;

    public Operation(String type, int parameter, int parameter2) {
        this.type = type;
        this.parameter = parameter;
        this.parameter2 = parameter2;
    }

    public abstract int execute(int input);

    public int getParameter() {
        return parameter;
    }

    public int getParameter2() {
        return parameter2;
    }

    public String getType() {
        return type;
    }
}
