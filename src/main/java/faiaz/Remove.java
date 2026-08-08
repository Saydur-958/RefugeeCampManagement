package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Remove implements Serializable {
    private int familyID,sizeOfFamily;
    private String headOfFamily,shelter,roomNo;
    private Boolean leavingPermanently,transferShelter;
    private LocalDate dateOfRemoval;

    public Remove(int familyID, int sizeOfFamily, String headOfFamily, String shelter, String roomNo, Boolean leavingPermanently, Boolean transferShelter, LocalDate dateOfRemoval) {
        this.familyID = familyID;
        this.sizeOfFamily = sizeOfFamily;
        this.headOfFamily = headOfFamily;
        this.shelter = shelter;
        this.roomNo = roomNo;
        this.leavingPermanently = leavingPermanently;
        this.transferShelter = transferShelter;
        this.dateOfRemoval = dateOfRemoval;
    }

    public int getFamilyID() {
        return familyID;
    }

    public void setFamilyID(int familyID) {
        this.familyID = familyID;
    }

    public int getSizeOfFamily() {
        return sizeOfFamily;
    }

    public void setSizeOfFamily(int sizeOfFamily) {
        this.sizeOfFamily = sizeOfFamily;
    }

    public String getHeadOfFamily() {
        return headOfFamily;
    }

    public void setHeadOfFamily(String headOfFamily) {
        this.headOfFamily = headOfFamily;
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

    public Boolean getLeavingPermanently() {
        return leavingPermanently;
    }

    public void setLeavingPermanently(Boolean leavingPermanently) {
        this.leavingPermanently = leavingPermanently;
    }

    public Boolean getTransferShelter() {
        return transferShelter;
    }

    public void setTransferShelter(Boolean transferShelter) {
        this.transferShelter = transferShelter;
    }

    public LocalDate getDateOfRemoval() {
        return dateOfRemoval;
    }

    public void setDateOfRemoval(LocalDate dateOfRemoval) {
        this.dateOfRemoval = dateOfRemoval;
    }

    @Override
    public String toString() {
        return "Remove{" +
                "familyID=" + familyID +
                ", sizeOfFamily=" + sizeOfFamily +
                ", headOfFamily='" + headOfFamily + '\'' +
                ", shelter='" + shelter + '\'' +
                ", roomNo='" + roomNo + '\'' +
                ", leavingPermanently=" + leavingPermanently +
                ", transferShelter=" + transferShelter +
                ", dateOfRemoval=" + dateOfRemoval +
                '}';
    }
}
