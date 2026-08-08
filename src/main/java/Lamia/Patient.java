package Lamia;

import java.io.Serializable;

public class Patient implements Serializable {

    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String bloodGroup;

    public Patient(String patientId, String name, int age,
                   String gender,
                   String bloodGroup) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;

        this.bloodGroup = bloodGroup;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }



    public String getBloodGroup() {
        return bloodGroup;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "age=" + age +
                ", patientId='" + patientId + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                '}';
    }

    public String toString (String Random){
        return patientId +","+ age+","+name+","+gender+","+bloodGroup+"\n";

    }
}
