package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Distribution implements Serializable {
    private int familyID,quantity;
    private String shelter,room,foodItem;
    private LocalDate distributionDate;
    private Boolean rice,lentils,oil,salt;

    public Distribution(int familyID, int quantity, String shelter, String room, String foodItem, LocalDate distributionDate, Boolean rice, Boolean lentils, Boolean oil, Boolean salt) {
        this.familyID = familyID;
        this.quantity = quantity;
        this.shelter = shelter;
        this.room = room;
        this.foodItem = foodItem;
        this.distributionDate = distributionDate;
        this.rice = rice;
        this.lentils = lentils;
        this.oil = oil;
        this.salt = salt;
    }

    public int getFamilyID() {
        return familyID;
    }

    public void setFamilyID(int familyID) {
        this.familyID = familyID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getShelter() {
        return shelter;
    }

    public void setShelter(String shelter) {
        this.shelter = shelter;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public LocalDate getDistributionDate() {
        return distributionDate;
    }

    public void setDistributionDate(LocalDate distributionDate) {
        this.distributionDate = distributionDate;
    }

    public Boolean getRice() {
        return rice;
    }

    public void setRice(Boolean rice) {
        this.rice = rice;
    }

    public Boolean getLentils() {
        return lentils;
    }

    public void setLentils(Boolean lentils) {
        this.lentils = lentils;
    }

    public Boolean getOil() {
        return oil;
    }

    public void setOil(Boolean oil) {
        this.oil = oil;
    }

    public Boolean getSalt() {
        return salt;
    }

    public void setSalt(Boolean salt) {
        this.salt = salt;
    }

    @Override
    public String toString() {
        return "Distribution{" +
                "familyID=" + familyID +
                ", quantity=" + quantity +
                ", shelter='" + shelter + '\'' +
                ", room='" + room + '\'' +
                ", foodItem='" + foodItem + '\'' +
                ", distributionDate=" + distributionDate +
                ", rice=" + rice +
                ", lentils=" + lentils +
                ", oil=" + oil +
                ", salt=" + salt +
                '}';
    }
}
