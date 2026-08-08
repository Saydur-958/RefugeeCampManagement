package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Entitled implements Serializable {
    private int familyID,entitledAmount;
    private String headOfFamily,familyCategory,shelter,roomNo;
    private Boolean childOrPregnant, disabledOrElderly;
    private LocalDate entitledDate;

    public Entitled(int familyID, int entitledAmount, String headOfFamily, String familyCategory, String shelter, String roomNo, Boolean childOrPregnant, Boolean disabledOrElderly, LocalDate entitledDate) {
        this.familyID = familyID;
        this.entitledAmount = entitledAmount;
        this.headOfFamily = headOfFamily;
        this.familyCategory = familyCategory;
        this.shelter = shelter;
        this.roomNo = roomNo;
        this.childOrPregnant = childOrPregnant;
        this.disabledOrElderly = disabledOrElderly;
        this.entitledDate = entitledDate;
    }

    public int getFamilyID() {
        return familyID;
    }

    public void setFamilyID(int familyID) {
        this.familyID = familyID;
    }

    public int getEntitledAmount() {
        return entitledAmount;
    }

    public void setEntitledAmount(int entitledAmount) {
        this.entitledAmount = entitledAmount;
    }

    public String getHeadOfFamily() {
        return headOfFamily;
    }

    public void setHeadOfFamily(String headOfFamily) {
        this.headOfFamily = headOfFamily;
    }

    public String getFamilyCategory() {
        return familyCategory;
    }

    public void setFamilyCategory(String familyCategory) {
        this.familyCategory = familyCategory;
    }

    public String getShelter() {
        return shelter;
    }

    public void setShelter(String shelter) {
        this.shelter = shelter;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public Boolean getChildOrPregnant() {
        return childOrPregnant;
    }

    public void setChildOrPregnant(Boolean childOrPregnant) {
        this.childOrPregnant = childOrPregnant;
    }

    public Boolean getDisabledOrElderly() {
        return disabledOrElderly;
    }

    public void setDisabledOrElderly(Boolean disabledOrElderly) {
        this.disabledOrElderly = disabledOrElderly;
    }

    public LocalDate getEntitledDate() {
        return entitledDate;
    }

    public void setEntitledDate(LocalDate entitledDate) {
        this.entitledDate = entitledDate;
    }

    @Override
    public String toString() {
        return "Entitled{" +
                "familyID=" + familyID +
                ", entitledAmount=" + entitledAmount +
                ", headOfFamily='" + headOfFamily + '\'' +
                ", familyCategory='" + familyCategory + '\'' +
                ", shelter='" + shelter + '\'' +
                ", roomNo='" + roomNo + '\'' +
                ", childOrPregnant=" + childOrPregnant +
                ", disabledOrElderly=" + disabledOrElderly +
                ", entitledDate=" + entitledDate +
                '}';
    }
}
