package Saydur;

import com.example.refugeecampmanagement.User;

import java.io.Serializable;
import java.util.List;

public class CampAdministrator extends User implements Serializable {
    protected List<String> managedCampIds;
    public CampAdministrator (int adminID, String adminName, String password, String email, List<String> managedCampIds) {
        super(adminID, adminName, password, email);
        this.managedCampIds = managedCampIds;
    }
    public CampAdministrator() {
        super();
    }


}
