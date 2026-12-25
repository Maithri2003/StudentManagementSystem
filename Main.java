import java.util.*;
import java.io.*;
class Student {
    int id;
    String name;
    String department;
    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}
public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
    loadStudents();
     int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    saveStudents();
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        students.add(new Student(id, name, department));
        saveStudents();
        System.out.println("Student added successfully!");
    }
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }
    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found!");
                s.display();
                return;
            }
        }
        System.out.println("Student not found!");
    }
    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Student s : students) {
            if (s.id == id) {
                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();
                System.out.print("Enter New Department: ");
                s.department = sc.nextLine();
                saveStudents();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }  
    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.id == id) {
                iterator.remove();
                saveStudents();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
    static void saveStudents() {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("students.txt"))) {
            for (Student s : students) {
                writer.write(s.id + "|" + s.name + "|" + s.department);
                writer.newLine();
            }
            } catch (IOException e) {
                System.out.println("Error saving student details!");
        }
    }
    static void loadStudents() {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", 3);
                if (data.length == 3) {
                    int id = Integer.parseInt(data[0]);
                    students.add(new Student(id, data[1], data[2]));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No saved student records yet.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading student details!");
        }
    }
}
