package Lamia;
import java.io.Serializable;

public class Inventory implements Serializable {

    private String supply;
    private String category;
    private Integer quantity;

    public Inventory(String category, Integer quantity, String supply) {
        this.category = category;
        this.quantity = quantity;
        this.supply = supply;
    }

    public String getCategory() {
        return category;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getSupply() {
        return supply;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "category='" + category + '\'' +
                ", supply='" + supply + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
