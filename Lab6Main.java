/**
 * Lab 06, Main class
 * Variant 11 (Task 1: c, a, b)
 * @author Oleksandr Diatel
 */
public class Lab6Main {

    public static void main(String[] args) {
        Lab6Institute kpi = new Lab6Institute("KPI");

        Lab6Faculty fiot = new Lab6Faculty("FIOT");
        fiot.addStudent(new Lab6Student("Oleksandr", "Diatel", "IA-6301", 96.5));
        fiot.addStudent(new Lab6Student("Myroslav", "Okhrymenko", "IA-6302", 88.0));
        fiot.addStudent(new Lab6Student("Vika", "Kovalenko", "IA-6303", 98.0));

        Lab6Faculty fpm = new Lab6Faculty("FPM");
        fpm.addStudent(new Lab6Student("Ivan", "Petrenko", "KP-6101", 91.0));
        fpm.addStudent(new Lab6Student("Olena", "Shevchenko", "KP-6102", 95.0));

        kpi.addFaculty(fiot);
        kpi.addFaculty(fpm);

        printResults(kpi);

        // Перевірка помилкових аргументів
        try {
            new Lab6Student("Test", "User", "IA-0001", 105.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade check -> EXCEPTION! " + e.getMessage());
        }

        try {
            Lab6Institute emptyInstitute = new Lab6Institute("Empty");
            emptyInstitute.getLargestFaculty();
        } catch (IllegalArgumentException e) {
            System.out.println("Empty institute check -> EXCEPTION! " + e.getMessage());
        }
    }

    static void printResults(Lab6Institute institute) {
        System.out.println("Institute: " + institute.getName());
        System.out.println("1) Total students: " + institute.getTotalStudentsCount());
        System.out.println("2) Largest faculty: " + institute.getLargestFaculty());
        System.out.println("3) Top students (95..100): " + institute.getTopStudents());
    }
}
