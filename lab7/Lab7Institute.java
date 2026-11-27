import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/**
 * Lab 07, Institute class
 * Variant 11 (Task 1: c - for-each, a - untyped Iterator, b - typed Iterator)
 * @author Oleksandr Diatel
 */
public class Lab7Institute {

    private String name;
    private Set<Lab7Faculty> faculties;

    public Lab7Institute(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Institute name is empty");
        }
        this.name = name;
        this.faculties = new TreeSet<Lab7Faculty>();
    }

    public String getName() {
        return name;
    }

    public Set<Lab7Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Lab7Faculty faculty) {
        if (faculty == null) {
            throw new IllegalArgumentException("Faculty is null");
        }
        faculties.add(faculty);
    }

    // Задача 1 (тип c): типізований цикл for-each
    public int getTotalStudentsCount() {
        int count = 0;
        for (Lab7Faculty f : faculties) {
            count = count + f.getStudents().size();
        }
        return count;
    }

    // Задача 2 (тип a): нетипізований ітератор
    @SuppressWarnings("rawtypes")
    public Lab7Faculty getLargestFaculty() {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("No faculties");
        }

        Lab7Faculty best = null;
        int max = -1;

        Iterator it = faculties.iterator();
        while (it.hasNext()) {
            Lab7Faculty f = (Lab7Faculty) it.next();
            if (f.getStudents().size() > max) {
                max = f.getStudents().size();
                best = f;
            }
        }
        return best;
    }

    // Задача 3 (тип b): типізований ітератор + простий Comparator
    public Set<Lab7Student> getTopStudents() {
        Set<Lab7Student> top = new TreeSet<Lab7Student>(new Comparator<Lab7Student>() {
            public int compare(Lab7Student a, Lab7Student b) {
                return a.getRecordBookNumber().compareTo(b.getRecordBookNumber());
            }
        });

        Iterator<Lab7Faculty> fIt = faculties.iterator();
        while (fIt.hasNext()) {
            Lab7Faculty f = fIt.next();
            Iterator<Lab7Student> sIt = f.getStudents().iterator();
            while (sIt.hasNext()) {
                Lab7Student s = sIt.next();
                if (s.getAverageGrade() >= 95 && s.getAverageGrade() <= 100) {
                    top.add(s);
                }
            }
        }
        return top;
    }
}
