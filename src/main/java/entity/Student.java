package entity;
import studentsmanagment.StudentInterface;

import java.time.LocalDate;

public class Student implements StudentInterface {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String nationality;
    private String address;
    private LocalDate birthDate;
    private String phoneNumber;

    public Student(int id, String firstName, String lastName, String email,
                   String gender, String nationality, String address,
                   LocalDate birthDate, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        this.nationality = nationality;
        this.address = address;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge() {
        return java.time.Period.between(birthDate, java.time.LocalDate.now()).getYears();
    }

    public String getGender() {
        return gender;
    }

    public String getNationality() {
        return nationality;
    }
}