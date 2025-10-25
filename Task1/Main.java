package Task1;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        // ======== TASK 1: ArrayList ========
        List<Student> students = new ArrayList<>();
        students.add(new Student("S001", "Alya", "Mathematics", "Bandung"));
        students.add(new Student("S002", "Bima", 102, "Jakarta"));
        students.add(new Student("S003", "Citra", "Computer Science", "Surabaya"));
        students.add(new Student("S004", "Damar", 205, "Yogyakarta"));
        students.add(new Student("S005", "Eka", "Physics", "Malang"));

        Collections.sort(students);

        System.out.println("=== ArrayList disortir berdasarkan nama ===");
        System.out.printf("%-6s | %-10s | %-20s | %-15s%n",
                "ID", "Name", "Department", "Address");
        System.out.println("------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf("%-6s | %-10s | %-20s | %-15s%n",
                    s.getStudentId(),
                    s.getName(),
                    s.getDepartmentAsText(),
                    s.getAddress());
        }

        // ======== TASK 2: Vector ========
        Vector<Student> vectorStudents = new Vector<>();
        vectorStudents.add(new Student("V001", "Nadia", "Computer Science", "Depok"));
        vectorStudents.add(new Student("V002", "Rafi", 999, "Bekasi"));
        vectorStudents.add(new Student("V003", "Sinta", "Information Systems", "Jakarta"));
        vectorStudents.add(new Student("V004", "Tegar", "Computer science", "Bandung"));
        vectorStudents.add(new Student("V005", "Uli", 123, "Bogor"));

        System.out.println("\n=== Student di Vector (Computer Science) ===");
        System.out.printf("%-6s | %-10s | %-20s | %-15s%n",
                "ID", "Name", "Department", "Address");
        System.out.println("------------------------------------------------------------");
        for (Student s : vectorStudents) {
            Object dept = s.getDepartment();
            if (dept instanceof String) {
                String d = (String) dept;
                if (d.equalsIgnoreCase("Computer Science")) {
                    System.out.printf("%-6s | %-10s | %-20s | %-15s%n",
                            s.getStudentId(),
                            s.getName(),
                            s.getDepartmentAsText(),
                            s.getAddress());
                }
            }
        }
    }
}
