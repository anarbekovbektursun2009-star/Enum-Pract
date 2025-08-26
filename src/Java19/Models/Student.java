package Java19.Models;

import Java19.Enums.Gender;
import Java19.Enums.Languges;

import java.time.LocalDate;

public class Student {
    private Long ID;
    private String firstName;
    private String lastName;
    private LocalDate date;
    private Gender gender;
    private Languges languages;
    private int phoneNumber;

    public Student() {
    }

    public Student(Long ID,String firstName, String lastName, LocalDate date, Gender gender, Languges languages,int phoneNumber) {
        this.ID=ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.date = date;
        this.gender = gender;
        this.languages = languages;
        this.phoneNumber=phoneNumber;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Languges getLanguages() {
        return languages;
    }

    public void setLanguages(Languges languages) {
        this.languages = languages;
    }

    public int getPhoneNumber() {return phoneNumber;}

    public void setPhoneNumber(int phoneNumber) {this.phoneNumber = phoneNumber;}

    @Override
    public String toString() {
        return "ID: "+ID+"\n"+
                "Name: " + firstName + " "+lastName + "\n" +
                "Date of Birth: " + date +"\n"+
                "Gender: " + gender +"\n"+
                "Language: " + languages +"\n"+
                "Phone Number: "+phoneNumber+"\n";
    }
}
