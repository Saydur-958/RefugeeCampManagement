package Lamia;
import java.io.Serializable;

public class MedicalRecord implements Serializable{
    private String patientId;



    private String diagnosis;

    private String treatment;
    private String prescribedMed;

    public MedicalRecord(String diagnosis, String patientId, String prescribedMed, String treatment) {
        this.diagnosis = diagnosis;
        this.patientId = patientId;
        this.prescribedMed = prescribedMed;
        this.treatment = treatment;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getPrescribedMed() {
        return prescribedMed;
    }

    @Override
    public String toString() {
        return "MedicalRecord{" +
                "diagnosis='" + diagnosis + '\'' +
                ", patientId='" + patientId + '\'' +
                ", treatment='" + treatment + '\'' +
                ", prescribedMed='" + prescribedMed + '\'' +
                '}';
    }
}