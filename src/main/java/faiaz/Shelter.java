package faiaz;

import java.io.Serializable;
import java.time.LocalDate;


public class Shelter implements Serializable {
    private int familyID,familySize,contactNum;
    private String familyHead,availableShelter,roomNo;
    private LocalDate dateOfAssign;
    private boolean requiredMedicalAssistance;

    public Shelter(int familyID, int familySize, int contactNum, String familyHead, String availableShelter, String roomNo, LocalDate dateOfAssign, boolean requiredMedicalAssistance) {
        this.familyID = familyID;
        this.familySize = familySize;
        this.contactNum = contactNum;
        this.familyHead = familyHead;
        this.availableShelter = availableShelter;
        this.roomNo = roomNo;
        this.dateOfAssign = dateOfAssign;
        this.requiredMedicalAssistance = requiredMedicalAssistance;
    }

    public int getFamilyID() {
        return familyID;
    }

    public void setFamilyID(int familyID) {
        this.familyID = familyID;
    }

    public int getFamilySize() {
        return familySize;
    }

    public void setFamilySize(int familySize) {
        this.familySize = familySize;
    }

    public int getContactNum() {
        return contactNum;
    }

    public void setContactNum(int contactNum) {
        this.contactNum = contactNum;
    }

    public String getFamilyHead() {
        return familyHead;
    }

    public void setFamilyHead(String familyHead) {
        this.familyHead = familyHead;
    }

    public String getAvailableShelter() {
        return availableShelter;
    }

    public void setAvailableShelter(String availableShelter) {
        this.availableShelter = availableShelter;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public LocalDate getDateOfAssign() {
        return dateOfAssign;
    }

    public void setDateOfAssign(LocalDate dateOfAssign) {
        this.dateOfAssign = dateOfAssign;
    }

    public boolean isRequiredMedicalAssistance() {
        return requiredMedicalAssistance;
    }

    public void setRequiredMedicalAssistance(boolean requiredMedicalAssistance) {
        this.requiredMedicalAssistance = requiredMedicalAssistance;
    }

    @Override
    public String toString() {
        return "Shelter{" +
                "familyID=" + familyID +
                ", familySize=" + familySize +
                ", contactNum=" + contactNum +
                ", familyHead='" + familyHead + '\'' +
                ", availableShelter='" + availableShelter + '\'' +
                ", roomNo='" + roomNo + '\'' +
                ", dateOfAssign=" + dateOfAssign +
                ", requiredMedicalAssistance=" + requiredMedicalAssistance +
                '}';
    }
}
