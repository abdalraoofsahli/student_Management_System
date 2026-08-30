package factory;

import studentsmanagment.StudentInterface;
import entity.Student;
import professorsmanagment.ProfessorsInterface;
import entity.Professor;
import java.time.LocalDate;

public class PersonFactory {

    public static StudentInterface createStudent(int id, String firstName, String lastName, String email,
                                                 String gender, String nationality, String address,
                                                 LocalDate birthDate, String phoneNumber) {
        return new Student(id, firstName, lastName, email, gender, nationality, address, birthDate, phoneNumber);
    }

    public static ProfessorsInterface crateProfessor (int id, String firstName, String lastName, String email,
                                                      String gender, String nationality, String address,
                                                      LocalDate birthDate, String phoneNumber, double salary , String subject) {
        return new Professor(id, firstName, lastName, email, gender, nationality, address, birthDate, phoneNumber, salary, subject);   }
}