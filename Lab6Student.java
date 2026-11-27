/**
 * Lab 06, Student class
 * Variant 11 (Task 1)
 * @author Oleksandr Diatel
 */
public class Lab6Student {

    private String firstName;
    private String lastName;
    private String recordBookNumber;
    private double averageGrade;

    public Lab6Student(String firstName, String lastName, String recordBookNumber, double averageGrade) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if (recordBookNumber == null || recordBookNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Record book number cannot be empty");
        }
        if (averageGrade < 0 || averageGrade > 100 || Double.isNaN(averageGrade)) {
            throw new IllegalArgumentException("Average grade must be between 0 and 100");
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
    public String toString() {
        return firstName + " " + lastName + " (" + recordBookNumber + ", grade=" + averageGrade + ")";
    }
}
