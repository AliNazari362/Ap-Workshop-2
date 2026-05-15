public class Student {

    private String firstName, lastName;

    // Student id contains 7 digits at least...
    private String id;
    private double grade;

    public Student(String firstName, String lastName, String id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;

        // By default...
        this.grade = 0.0;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public double getGrade() {
        return grade;
    }

    public String getId() {
        return id;
    }

    public void printStudentInfo() {
        System.out.println(
            firstName + " " + lastName + 
            "\nID: " + id + "\nGRADE: " + grade);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setId(String id) {
        if (id.length() < 7) {
            System.out.println("Student id is not correct...");
            return;
        }
        this.id = id;
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 20)
            this.grade = grade;
        else
            System.out.println("Grade must be between from 0 to 20.");
    }

}
