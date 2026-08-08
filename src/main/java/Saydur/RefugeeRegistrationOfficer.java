package Saydur;

import com.example.refugeecampmanagement.User;

import java.io.Serializable;

public class RefugeeRegistrationOfficer extends User implements Serializable {
    protected String assignedStationId;

    public RefugeeRegistrationOfficer(int officerId, String name, String password, String email, String assignedStationId) {
        super(officerId, name, password, email);
        this.assignedStationId = assignedStationId;
    }

    public RefugeeRegistrationOfficer() {
        super();
    }



}
