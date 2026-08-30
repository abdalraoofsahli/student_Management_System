package coursemanagment;

import factory.CourseFactory;

import java.util.ArrayList;
import java.util.Scanner;

public class AddCourse {

    ArrayList<CourseInterface> kurse =  new ArrayList<>();

    public void addKurs(Scanner sc) {

        System.out.println("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();
        sc.nextLine();

        System.out.print("Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        CourseInterface kurs = CourseFactory.createKurs(name, id, number);

        kurse.add(kurs);

        System.out.println("Kurs wurde hinzugefügt: " + kurs.getName());

    }
}
