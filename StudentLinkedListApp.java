// StudentLinkedListApp.java
import java.io.*;
import java.util.*;

public class StudentLinkedListApp {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Student> students = new LinkedList<>();

        System.out.println("=== University of Northeast Dallas: Student Entry ===");
        boolean keepGoing = true;
        while (keepGoing) {
            System.out.print("Student Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Address: ");
            String address = sc.nextLine().trim();
            double gpa = -1;
            while (true) {
                try {
                    System.out.print("GPA (0.0 - 4.0): ");
                    gpa = Double.parseDouble(sc.nextLine().trim());
                    if (gpa < 0.0 || gpa > 4.0) throw new IllegalArgumentException();
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter a valid GPA between 0.0 and 4.0.");
                }
            }
            students.add(new Student(name, address, gpa));
            System.out.print("Add another student? (Y/N): ");
            keepGoing = sc.nextLine().trim().equalsIgnoreCase("Y");
        }

        students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("students_sorted.txt"))) {
            bw.write("University of Northeast Dallas - Sorted Student Roster\n");
            bw.write("Name | Address | GPA\n");
            for (Student s : students) {
                bw.write(String.format("%s | %s | %.2f%n", s.getName(), s.getAddress(), s.getGpa()));
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        System.out.println("Saved sorted roster to students_sorted.txt");
        sc.close();
    }
}
