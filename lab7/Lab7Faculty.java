import java.util.Set;
import java.util.TreeSet;

/**
 * Lab 07, Faculty class
 * Variant 11 (Task 1 with TreeSet)
 * @author Oleksandr Diatel
 */
public class Lab7Faculty implements Comparable<Lab7Faculty> {

    private String name;
    private Set<Lab7Student> students;

    public Lab7Faculty(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Faculty name is empty");
        }
        this.name = name;
        this.students = new TreeSet<Lab7Student>();
    }

    public String getName() {
        return name;
    }

    public Set<Lab7Student> getStudents() {
        return students;
    }

    public void addStudent(Lab7Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student is null");
        }
        students.add(student);
    }

    @Override
    public int compareTo(Lab7Faculty other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + " (" + students.size() + ")";
    }
}
