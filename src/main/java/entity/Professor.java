package entity;

import professorsmanagment.ProfessorsInterface;

import java.time.LocalDate;

public class Professor implements ProfessorsInterface {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String nationality;
    private String address;
    private LocalDate birthDate;
    private String phoneNumber;
    private double salary;
    private String subject;

    public Professor(int id , String firstName, String lastName,
                     String email, String gender, String nationality,
                     String address, LocalDate birthDate, String phoneNumber,
                     double salary, String subject)
     {
         this.id = id;
         this.firstName = firstName;
         this.lastName = lastName;
         this.email = email;
         this.gender = gender;
         this.nationality = nationality;
         this.address = address;
         this.birthDate = birthDate;
         this.phoneNumber = phoneNumber;
         this.salary = salary;
         this.subject = subject;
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
    public String getGender() {
        return gender;
    }
    public String getNationality() {
        return nationality;
    }
    public String getAddress() {
        return address;
    }
    public int getAge() {
        return java.time.Period.between(birthDate, java.time.LocalDate.now()).getYears();
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getSalary() {
        return salary;
    }
    public String getSubject() {
        return subject;
    }
}
