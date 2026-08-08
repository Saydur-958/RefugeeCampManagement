package Lamia;

import java.io.Serializable;
import java.time.LocalDate;

public class Appointment implements Serializable {
    private String patientID;
    private LocalDate appointmentDate;
    private String appointmentTime;

    public Appointment(LocalDate appointmentDate, String appointmentTime, String patientID) {
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.patientID = patientID;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getPatientID() {
        return patientID;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentDate=" + appointmentDate +
                ", patientID='" + patientID + '\'' +
                ", appointmentTime='" + appointmentTime + '\'' +
                '}';
    }
}
