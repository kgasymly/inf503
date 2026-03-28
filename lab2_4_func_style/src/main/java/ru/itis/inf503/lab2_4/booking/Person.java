package ru.itis.inf503.lab2_4.booking;

public class Person {
    private String gender;
    private String birthdate;
    private String fromcity;


    public Person () {}
    public Person(String gender, String birthdate, String fromcity) {
        this.gender = gender;
        this.birthdate = birthdate;
        this.fromcity = fromcity;
    }

    @Override
    public String toString() {
        return "Person{" +
                "gender='" + gender + '\'' +
                ", birthdate='" + birthdate + '\'' +
                ", fromcity='" + fromcity + '\'' +
                '}';
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public String getFromcity() {
        return fromcity;
    }

    public void setFromcity(String fromcity) {
        this.fromcity = fromcity;
    }
}
