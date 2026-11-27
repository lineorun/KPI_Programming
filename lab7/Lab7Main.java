/**
 * Lab 07, Main class
 * Variant 11 (Task 1)
 * @author Oleksandr Diatel
 */
public class Lab7Main {

    public static void main(String[] args) {
        Lab7Institute kpi = new Lab7Institute("KPI");

        Lab7Faculty fiot = new Lab7Faculty("FIOT");
        fiot.addStudent(new Lab7Student("Oleksandr", "Diatel", "IA-6301", 96.5));
        fiot.addStudent(new Lab7Student("Myroslav", "Okhrymenko", "IA-6302", 88.0));
        fiot.addStudent(new Lab7Student("Vika", "Kovalenko", "IA-6303", 98.0));

        Lab7Faculty fpm = new Lab7Faculty("FPM");
        fpm.addStudent(new Lab7Student("Ivan", "Petrenko", "KP-6101", 91.0));
        fpm.addStudent(new Lab7Student("Olena", "Shevchenko", "KP-6102", 95.0));

        kpi.addFaculty(fiot);
        kpi.addFaculty(fpm);

        printResults(kpi);

        try {
            new Lab7Student("Test", "User", "IA-0001", 120.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade -> EXCEPTION! " + e.getMessage());
        }

        try {
            Lab7Institute empty = new Lab7Institute("Empty");
            empty.getLargestFaculty();
        } catch (IllegalArgumentException e) {
            System.out.println("Empty institute -> EXCEPTION! " + e.getMessage());
        }
    }

    static void printResults(Lab7Institute institute) {
        System.out.println("Institute: " + institute.getName());
        System.out.println("1) Total students: " + institute.getTotalStudentsCount());
        System.out.println("2) Largest faculty: " + institute.getLargestFaculty());
        System.out.println("3) Top students (95..100): " + institute.getTopStudents());
    }
}
