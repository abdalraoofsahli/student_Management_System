package org.example;
import ProfessorVerwaltung.AddProfessor;
import studentenVerwaltung.AddStudent;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AddStudent addStudent = new AddStudent();
        AddProfessor addProfessor = new AddProfessor();

        System.out.println("Wähle bitte deinen Service aus:");
        System.out.println("1. Studenten Verwaltung");
        System.out.println("2. Professoren Verwaltung");
        System.out.println("3. Anzahl der Professor und der Studenten Anzeigen");

        int choice = sc.nextInt();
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
            int choice1 = sc.nextInt();
            System.out.println("1. Professoren Hinzufügen");
            System.out.println("2. Professor Löschen");
            //TODO
            System.out.println("3. Professor Suchen");
            //TODO
            System.out.println("4. Anzahl der Professor Anzeigen");
            //TODO
            if(choice1 == 1) {
                addProfessor.addProfessor(sc);
            }
        }
    }
}