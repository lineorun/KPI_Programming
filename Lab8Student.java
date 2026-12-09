public class Lab8Student {

    private String firstName;
    private String lastName;
    private String recordBookNumber;
    private double averageGrade;

    public Lab8Student(String firstName, String lastName, String recordBookNumber, double averageGrade) {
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
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Lab8Student other = (Lab8Student) obj;
        return recordBookNumber.equals(other.recordBookNumber);
    }

    @Override
    public int hashCode() {
        return recordBookNumber.hashCode();
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + recordBookNumber + ", " + averageGrade + ")";
    }
}
