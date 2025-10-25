package Task1;
public class Student implements Comparable<Student> {
    private String studentId;
    private String name;
    private Object department; // bisa String atau Integer
    private String address;

    public Student(String studentId, String name, String department, String address) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.address = address;
    }

    public Student(String studentId, String name, int departmentCode, String address) {
        this.studentId = studentId;
        this.name = name;
        this.department = departmentCode;
        this.address = address;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public Object getDepartment() {
        return department;
    }

    public String getDepartmentAsText() {
        return (department instanceof String)
                ? (String) department
                : String.valueOf(department);
    }

    public String getAddress() {
        return address;
    }

    @Override
    public int compareTo(Student other) {
        if (other == null) return 1;
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return String.format(
                "Student{id=%s, name=%s, department=%s, address=%s}",
                studentId, name, getDepartmentAsText(), address
        );
    }
}
