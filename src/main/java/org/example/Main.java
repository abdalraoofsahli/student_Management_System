package org.example;
import professorsmanagment.AddProfessor;
import coursemanagment.AddCourse;
import service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService addStudent = new StudentService();
        AddProfessor addProfessor = new AddProfessor();
        AddCourse addKurs = new AddCourse();

        System.out.println("Wähle bitte deinen Service aus:");
        System.out.println("1. Studenten Verwaltung");
        System.out.println("2. Professoren Verwaltung");
        System.out.println("3. Kurse Verwaltung");
        System.out.println("4. Anzahl der Professor und der Studenten Anzeigen");

        int choice = sc.nextInt();   //f8 , Controller
        sc.nextLine(); // wichtig nach nextInt()

        if (choice == 1) {
            System.out.println("1. Studenten Hinzufügen");
            System.out.println("2. Student Löschen" );
            //TODO
            System.out.println("3. Student Suchen");
            //TODO
            System.out.println("4. Anzahl der Studenten Anzeigen");
            //TODO
            System.out.println("5. Student in Kurs einschreiben");
            //TODO
            int choice1 = sc.nextInt();
            if(choice1 == 1) {
                addStudent.addStudent(sc);
            }
        }
        if (choice == 2) {
            System.out.println("1. Professoren Hinzufügen");
            System.out.println("2. Professor Löschen");
            //TODO
            System.out.println("3. Professor Suchen");
            //TODO
            System.out.println("4. Anzahl der Professor Anzeigen");
            //TODO
            int choice1 = sc.nextInt();
            if(choice1 == 1) {
                addProfessor.addProfessor(sc);
            }
        }

        if (choice == 3) {
            System.out.println("1. Ein Kurs Hinzufügen");
            System.out.println("2. Ein Kurs Löschen");
            //TODO
            System.out.println("3. Professor Suchen");
            //TODO
            System.out.println("4. Anzahl der Professor Anzeigen");
            //TODO
            int choice1 = sc.nextInt();
            if(choice1 == 1) {
                addKurs.addKurs(sc);
            }
        }
    }
}