package Saydur;

import java.io.Serializable;

public class RefugeeSaydur implements Serializable {
    private int Age, FamilySize;
    private String Name, Gender, Nationality;

    public RefugeeSaydur(int age, int familySize, String name, String gender, String nationality) {
        Age = age;
        FamilySize = familySize;
        Name = name;
        Gender = gender;
        Nationality = nationality;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public int getFamilySize() {
        return FamilySize;
    }

    public void setFamilySize(int familySize) {
        FamilySize = familySize;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getNationality() {
        return Nationality;
    }

    public void setNationality(String nationality) {
        Nationality = nationality;
    }

    @Override
    public String toString() {
        return "RefugeeSaydur{" +
                "Age=" + Age +
                ", FamilySize=" + FamilySize +
                ", Name='" + Name + '\'' +
                ", Gender='" + Gender + '\'' +
                ", Nationality='" + Nationality + '\'' +
                '}';
    }
}
