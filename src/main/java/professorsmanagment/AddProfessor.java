package professorsmanagment;

import factory.PersonFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddProfessor {
    private List<ProfessorsInterface> Professor =  new ArrayList<>();
    public void addProfessor(Scanner sc){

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

        System.out.println("Salary");
        int salary = sc.nextInt();

        System.out.println("Subject");
        String subject = sc.nextLine();

        ProfessorsInterface professor = PersonFactory.crateProfessor(
                id,
                firstName,
                lastName,
                email,
                gender,
                nationality,
                address,
                birthDate,
                phoneNumber,
                salary,
                subject
        );
        Professor.add(professor);
        System.out.println("Student wurde hinzugefügt: " + professor.getFullName());

    }

}
