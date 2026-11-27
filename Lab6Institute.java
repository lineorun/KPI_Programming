import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Lab 06, Institute class
 * Variant 11 (Task 1: c - for-each, a - untyped Iterator, b - typed Iterator)
 * @author Oleksandr Diatel
 */
public class Lab6Institute {

    private String name;
    private List<Lab6Faculty> faculties;

    public Lab6Institute(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Institute name cannot be empty");
        }
        this.name = name;
        this.faculties = new ArrayList<Lab6Faculty>();
    }

    public String getName() {
        return name;
    }

    public List<Lab6Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Lab6Faculty faculty) {
        if (faculty == null) {
            throw new IllegalArgumentException("Faculty cannot be null");
        }
        faculties.add(faculty);
    }

    // Задача 1 (тип c): типізований цикл for-each
    public int getTotalStudentsCount() {
        int total = 0;
        for (Lab6Faculty faculty : faculties) {
            total += faculty.getStudents().size();
        }
        return total;
    }

    // Задача 2 (тип a): нетипізований ітератор
    @SuppressWarnings("rawtypes")
    public Lab6Faculty getLargestFaculty() {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("Institute has no faculties");
        }

        Lab6Faculty maxFaculty = null;
        int maxCount = -1;

        Iterator iterator = faculties.iterator();
        while (iterator.hasNext()) {
            Lab6Faculty faculty = (Lab6Faculty) iterator.next();
            int count = faculty.getStudents().size();
            if (count > maxCount) {
                maxCount = count;
                maxFaculty = faculty;
            }
        }
        return maxFaculty;
    }

    // Задача 3 (тип b): типізований ітератор
    public List<Lab6Student> getTopStudents() {
        List<Lab6Student> result = new ArrayList<Lab6Student>();

        Iterator<Lab6Faculty> facultyIterator = faculties.iterator();
        while (facultyIterator.hasNext()) {
            Lab6Faculty faculty = facultyIterator.next();
            Iterator<Lab6Student> studentIterator = faculty.getStudents().iterator();
            while (studentIterator.hasNext()) {
                Lab6Student student = studentIterator.next();
                if (student.getAverageGrade() >= 95.0 && student.getAverageGrade() <= 100.0) {
                    result.add(student);
                }
            }
        }
        return result;
    }
}
