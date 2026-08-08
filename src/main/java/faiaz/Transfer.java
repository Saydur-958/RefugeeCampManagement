package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Transfer implements Serializable{
    private int familyID;
    private  String familyHead, currentShelter,currentRoom,newShelter,newRoom;
    private LocalDate transferDate;

    public Transfer(int familyID, String familyHead, String currentShelter, String currentRoom, String newShelter, String newRoom, LocalDate transferDate) {
        this.familyID = familyID;
        this.familyHead = familyHead;
        this.currentShelter = currentShelter;
        this.currentRoom = currentRoom;
        this.newShelter = newShelter;
        this.newRoom = newRoom;
        this.transferDate = transferDate;
    }

    public int getFamilyID() {
        return familyID;
    }

    public void setFamilyID(int familyID) {
        this.familyID = familyID;
    }

    public String getFamilyHead() {
        return familyHead;
    }

    public void setFamilyHead(String familyHead) {
        this.familyHead = familyHead;
    }

    public String getCurrentShelter() {
        return currentShelter;
    }

    public void setCurrentShelter(String currentShelter) {
        this.currentShelter = currentShelter;
    }

    public String getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(String currentRoom) {
        this.currentRoom = currentRoom;
    }

    public String getNewShelter() {
        return newShelter;
    }

    public void setNewShelter(String newShelter) {
        this.newShelter = newShelter;
    }

    public String getNewRoom() {
        return newRoom;
    }

    public void setNewRoom(String newRoom) {
        this.newRoom = newRoom;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDate transferDate) {
        this.transferDate = transferDate;
    }

    @Override
    public String toString() {
        return "Transfer{" +
                "familyID=" + familyID +
                ", familyHead='" + familyHead + '\'' +
                ", currentShelter='" + currentShelter + '\'' +
                ", currentRoom='" + currentRoom + '\'' +
                ", newShelter='" + newShelter + '\'' +
                ", newRoom='" + newRoom + '\'' +
                ", transferDate=" + transferDate +
                '}';
    }
}
