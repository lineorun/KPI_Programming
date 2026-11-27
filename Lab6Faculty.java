import java.util.ArrayList;
import java.util.List;

/**
 * Lab 06, Faculty class
 * Variant 11 (Task 1)
 * @author Oleksandr Diatel
 */
public class Lab6Faculty {

    private String name;
    private List<Lab6Student> students;

    public Lab6Faculty(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Faculty name cannot be empty");
        }
        this.name = name;
        this.students = new ArrayList<Lab6Student>();
    }

    public String getName() {
        return name;
    }

    public List<Lab6Student> getStudents() {
        return students;
    }

    public void addStudent(Lab6Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        students.add(student);
    }

    @Override
    public String toString() {
        return name + " (students: " + students.size() + ")";
    }
}
