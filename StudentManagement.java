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
            }
            else System.out.println("Invalid Choice!");
        }
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        String roll = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Class: ");
        String clas = sc.nextLine();
        students.add(roll + " | " + name + " | " + clas);
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) System.out.println("No Students Found!");
        else {
            System.out.println("\n--- All Students ---");
            for (String s : students) System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        String roll = sc.nextLine();
        for (String s : students) {
            if (s.startsWith(roll)) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    static void deleteStudent() {
        System.out.print("Enter Roll No to Delete: ");
        String roll = sc.nextLine();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).startsWith(roll)) {
                students.remove(i);
                System.out.println("Student Deleted!");
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter("students.txt");
            for (String s : students) fw.write(s + "\n");
            fw.close();
        } catch (Exception e) { System.out.println("Error Saving!"); }
    }

    static void loadFromFile() {
        try {
            File f = new File("students.txt");
            if (!f.exists()) return;
            Scanner fs = new Scanner(f);
            while (fs.hasNextLine()) students.add(fs.nextLine());
            fs.close();
        } catch (Exception e) {}
    }
}
