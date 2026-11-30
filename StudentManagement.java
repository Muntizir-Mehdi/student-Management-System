import java.util.*;
import java.io.*;

public class StudentManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> students = new ArrayList<>();

    public static void main(String[] args) {
        loadFromFile();
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) addStudent();
            else if (choice == 2) viewStudents();
            else if (choice == 3) searchStudent();
            else if (choice == 4) deleteStudent();
            else if (choice == 5) {
                saveToFile();
                System.out.println("Data Saved! Bye Bye!");
                break;
            } else {
                System.out.println("Invalid Choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        String roll = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Class: ");
        String clas = sc.nextLine();
        students
