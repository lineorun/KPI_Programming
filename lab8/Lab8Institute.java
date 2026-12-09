import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Lab8Institute {

    private String name;
    private Set<Lab8Faculty> faculties;
    private Map<String, Lab8Student> studentByRecordBook;

    public Lab8Institute(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Institute name is empty");
        }
        this.name = name;
        this.faculties = new HashSet<Lab8Faculty>();
        this.studentByRecordBook = new HashMap<String, Lab8Student>();
    }

    public String getName() {
        return name;
    }

    public Set<Lab8Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Lab8Faculty faculty) {
        if (faculty == null) {
            throw new IllegalArgumentException("Faculty is null");
        }
        faculties.add(faculty);
        for (Lab8Student s : faculty.getStudents()) {
            studentByRecordBook.put(s.getRecordBookNumber(), s);
        }
    }

    public int getTotalStudentsCount() {
        int count = 0;
        for (Lab8Faculty f : faculties) {
            count = count + f.getStudents().size();
        }
        return count;
    }

    @SuppressWarnings("rawtypes")
    public Lab8Faculty getLargestFaculty() {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("No faculties");
        }

        Lab8Faculty best = null;
        int max = -1;

        Iterator it = faculties.iterator();
        while (it.hasNext()) {
            Lab8Faculty f = (Lab8Faculty) it.next();
            if (f.getStudents().size() > max) {
                max = f.getStudents().size();
                best = f;
            }
        }
        return best;
    }

    public Set<Lab8Student> getTopStudents() {
        Set<Lab8Student> top = new HashSet<Lab8Student>();

        Iterator<Lab8Faculty> fIt = faculties.iterator();
        while (fIt.hasNext()) {
            Lab8Faculty f = fIt.next();
            Iterator<Lab8Student> sIt = f.getStudents().iterator();
            while (sIt.hasNext()) {
                Lab8Student s = sIt.next();
                if (s.getAverageGrade() >= 95 && s.getAverageGrade() <= 100) {
                    top.add(s);
                }
            }
        }
        return top;
    }

    public Lab8Student findStudentByRecordBook(String recordBookNumber) {
        if (recordBookNumber == null || recordBookNumber.isEmpty()) {
            throw new IllegalArgumentException("Record book number is empty");
        }
        return studentByRecordBook.get(recordBookNumber);
    }

    public Map<String, Integer> getStudentsCountByFaculty() {
        Map<String, Integer> stats = new HashMap<String, Integer>();
        for (Lab8Faculty f : faculties) {
            stats.put(f.getName(), f.getStudents().size());
        }
        return stats;
    }
}
