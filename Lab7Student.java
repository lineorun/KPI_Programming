/**
 * Lab 07, Student class
 * Variant 11 (Task 1 with TreeSet)
 * @author Oleksandr Diatel
 */
public class Lab7Student implements Comparable<Lab7Student> {

    private String firstName;
    private String lastName;
    private String recordBookNumber;
    private double averageGrade;

    public Lab7Student(String firstName, String lastName, String recordBookNumber, double averageGrade) {
        if (firstName == null || firstName.isEmpty()) {
            throw new IllegalArgumentException("First name is empty");
        }
        if (lastName == null || lastName.isEmpty()) {
            throw new IllegalArgumentException("Last name is empty");
        }
        if (recordBookNumber == null || recordBookNumber.isEmpty()) {
            throw new IllegalArgumentException("Record book number is empty");
        }
        if (averageGrade < 0 || averageGrade > 100) {
            throw new IllegalArgumentException("Invalid average grade");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.recordBookNumber = recordBookNumber;
        this.averageGrade = averageGrade;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    @Override
    public int compareTo(Lab7Student other) {
        return this.recordBookNumber.compareTo(other.recordBookNumber);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + recordBookNumber + ", " + averageGrade + ")";
    }
}
