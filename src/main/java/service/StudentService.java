package service;
import factory.PersonFactory;
import entity.Student;
import repo.StudentRepo;
import studentsmanagment.StudentInterface;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentService {

    private List<StudentInterface> students = new ArrayList<>();

    private StudentRepo studentRepo;

    public StudentService() {
        studentRepo = new StudentRepo();
    }

    public void addStudent(Scanner sc) {

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("First name: ");
        String firstName = sc.nextLine();

        System.out.print("Last name: ");
        String lastName = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Nationality: ");
        String nationality = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("Birth date (yyyy-mm-dd): ");
        LocalDate birthDate = LocalDate.parse(sc.nextLine());

        System.out.print("Phone number: ");
        String phoneNumber = sc.nextLine();

        StudentInterface student = PersonFactory.createStudent(
                id,
                firstName,
                lastName,
                email,
                gender,
                nationality,
                address,
                birthDate,
                phoneNumber
        );

        students.add(student);

        System.out.println("Student wurde hinzugefügt: " + student.getFullName());
    }


    public Student getStudentById(int id) {
        return studentRepo.get(id);
    }

}