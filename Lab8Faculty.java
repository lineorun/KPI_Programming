import java.util.HashSet;
import java.util.Set;

public class Lab8Faculty {

    private String name;
    private Set<Lab8Student> students;

    public Lab8Faculty(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Faculty name is empty");
        }
        this.name = name;
        this.students = new HashSet<Lab8Student>();
    }

    public String getName() {
        return name;
    }

    public Set<Lab8Student> getStudents() {
        return students;
    }

    public void addStudent(Lab8Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student is null");
        }
        students.add(student);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Lab8Faculty other = (Lab8Faculty) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + students.size() + ")";
    }
}
