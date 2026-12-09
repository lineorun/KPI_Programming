/**
 * Lab 08
 * Variant 11 
 * @author Oleksandr Diatel
 */
public class Lab8Main {

    public static void main(String[] args) {
        Lab8Institute kpi = new Lab8Institute("KPI");

        Lab8Faculty ia = new Lab8Faculty("IA");
        ia.addStudent(new Lab8Student("Oleksandr", "Diatel", "IA-6301", 96.5));
        ia.addStudent(new Lab8Student("Volodymyr", "Voloshkevych", "IA-6102", 95.0));
        ia.addStudent(new Lab8Student("Yaroslav", "Ratushnyk", "IA-6203", 89.0));

        Lab8Faculty ik = new Lab8Faculty("IK");
        ik.addStudent(new Lab8Student("Myroslav", "Okhrymenko", "IK-6301", 91.5));
        ik.addStudent(new Lab8Student("Oleksandra", "Ladnenko", "IK-6302", 98.0));
        ik.addStudent(new Lab8Student("Oleksandr", "Kior", "IK-6303", 97.0));

        kpi.addFaculty(ia);
        kpi.addFaculty(ik);

        printResults(kpi);

        try {
            new Lab8Student("Test", "User", "IA-6399", 120.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade -> EXCEPTION! " + e.getMessage());
        }

        try {
            Lab8Institute empty = new Lab8Institute("Empty");
            empty.getLargestFaculty();
        } catch (IllegalArgumentException e) {
            System.out.println("Empty institute -> EXCEPTION! " + e.getMessage());
        }

        try {
            kpi.findStudentByRecordBook("");
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown record book -> EXCEPTION! " + e.getMessage());
        }
    }

    static void printResults(Lab8Institute institute) {
        System.out.println("Institute: " + institute.getName());
        System.out.println("1) Total students: " + institute.getTotalStudentsCount());
        System.out.println("2) Largest faculty: " + institute.getLargestFaculty());
        System.out.println("3) Top students (95..100): " + institute.getTopStudents());
        System.out.println("4) Find by record book IK-6302: " + institute.findStudentByRecordBook("IK-6302"));
        System.out.println("5) Students count by faculty (Map): " + institute.getStudentsCountByFaculty());
    }
}
