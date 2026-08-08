package Saydur;

import java.io.Serializable;
import java.time.LocalDate;

public class IncomingShipment implements Serializable {
    private String IncProduct, Supplier, PurOrder, RecStaff;
    private LocalDate IncDate;

    public IncomingShipment(String incProduct, String supplier, String purOrder, String recStaff, LocalDate incDate) {
        IncProduct = incProduct;
        Supplier = supplier;
        PurOrder = purOrder;
        RecStaff = recStaff;
        IncDate = incDate;
    }

    public String getIncProduct() {
        return IncProduct;
    }

    public void setIncProduct(String incProduct) {
        IncProduct = incProduct;
    }

    public String getSupplier() {
        return Supplier;
    }

    public void setSupplier(String supplier) {
        Supplier = supplier;
    }

    public String getPurOrder() {
        return PurOrder;
    }

    public void setPurOrder(String purOrder) {
        PurOrder = purOrder;
    }

    public String getRecStaff() {
        return RecStaff;
    }

    public void setRecStaff(String recStaff) {
        RecStaff = recStaff;
    }

    public LocalDate getIncDate() {
        return IncDate;
    }

    public void setIncDate(LocalDate incDate) {
        IncDate = incDate;
    }

    @Override
    public String toString() {
        return "IncomingShipment{" +
                "IncProduct='" + IncProduct + '\'' +
                ", Supplier='" + Supplier + '\'' +
                ", PurOrder='" + PurOrder + '\'' +
                ", RecStaff='" + RecStaff + '\'' +
                ", IncDate=" + IncDate +
                '}';
    }
}
