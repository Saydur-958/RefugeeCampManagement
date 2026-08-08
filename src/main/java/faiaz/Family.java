package faiaz;

import java.io.Serializable;
import java.time.LocalDate;

public class Family implements Serializable {
    private int familyId, contactNumber, sizeOfFamily;
    private String headOfFamily, previousAddress;
    private LocalDate registrationDate;
    private boolean hasChildrenElderlyDisabled;

    public Family(int familyId, int contactNumber, int sizeOfFamily, String headOfFamily, String previousAddress, LocalDate registrationDate, boolean hasChildrenElderlyDisabled) {
        this.familyId = familyId;
        this.contactNumber = contactNumber;
        this.sizeOfFamily = sizeOfFamily;
        this.headOfFamily = headOfFamily;
        this.previousAddress = previousAddress;
        this.registrationDate = registrationDate;
        this.hasChildrenElderlyDisabled = hasChildrenElderlyDisabled;
    }

    public int getFamilyId() {
        return familyId;
    }

    public void setFamilyId(int familyId) {
        this.familyId = familyId;
    }

    public int getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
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

    public String getPreviousAddress() {
        return previousAddress;
    }

    public void setPreviousAddress(String previousAddress) {
        this.previousAddress = previousAddress;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isHasChildrenElderlyDisabled() {
        return hasChildrenElderlyDisabled;
    }

    public void setHasChildrenElderlyDisabled(boolean hasChildrenElderlyDisabled) {
        this.hasChildrenElderlyDisabled = hasChildrenElderlyDisabled;
    }

    @Override
    public String toString() {
        return "Family{" +
                "familyId=" + familyId +
                ", contactNumber=" + contactNumber +
                ", sizeOfFamily=" + sizeOfFamily +
                ", headOfFamily='" + headOfFamily + '\'' +
                ", previousAddress='" + previousAddress + '\'' +
                ", registrationDate=" + registrationDate +
                ", hasChildrenElderlyDisabled=" + hasChildrenElderlyDisabled +
                '}';
    }
}
