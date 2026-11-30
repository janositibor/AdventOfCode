package tzjanosi.y2019.day14;

import java.util.Map;

public class Reaction {
    private Map<String, Integer> components;
    private Map<String, Integer> product;

    public Reaction(Map<String, Integer> components, Map<String, Integer> product) {
        this.components = components;
        this.product = product;
    }

    public String getProductName() {
        return product.keySet().stream()
                .findAny()
                .orElseThrow(() -> new IllegalStateException("No product name found!"));
    }

    public Map<String, Integer> getComponents() {
        return components;
    }

    public Map<String, Integer> getProduct() {
        return product;
    }

    @Override
    public String toString() {
        return "Reaction{" +
                "components=" + components +
                ", product=" + product +
                '}' + "\n";
    }
}
