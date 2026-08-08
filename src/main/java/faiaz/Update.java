package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Update implements Serializable {
    private String foodItem,unit,operation,source;
    private int currentStock,quantity;
    private LocalDate updateDate;

    public Update(String foodItem, String unit, String operation, String source, int currentStock, int quantity, LocalDate updateDate) {
        this.foodItem = foodItem;
        this.unit = unit;
        this.operation = operation;
        this.source = source;
        this.currentStock = currentStock;
        this.quantity = quantity;
        this.updateDate = updateDate;
    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }

    @Override
    public String toString() {
        return "Update{" +
                "foodItem='" + foodItem + '\'' +
                ", unit='" + unit + '\'' +
                ", operation='" + operation + '\'' +
                ", source='" + source + '\'' +
                ", currentStock=" + currentStock +
                ", quantity=" + quantity +
                ", updateDate=" + updateDate +
                '}';
    }
}
