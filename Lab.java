public class Lab {

    private Student[] students;
    private String teacherName;
    private String dayOfWeek;
    private int maxSize;
    private int currentSize;
    private double avgGrade;

    public Lab(String teacherName, String dayOfWeek, int maxSize) {
        this.teacherName = teacherName;
        this.dayOfWeek = dayOfWeek;
        this.maxSize = maxSize;

        // Create an array of students with the size of "maxSize"
        students = new Student[maxSize];
        avgGrade = 0.0;
        currentSize = 0;
    }

    public void calAvg() {
        for (int i = 0; i < currentSize; i++)
            avgGrade += students[i].getGrade();
        avgGrade = avgGrade / currentSize;
    }

    public void enrollStudent(Student std) {
        students[currentSize++] = std;
    }

    public double getAvgGrade() {
        return avgGrade;
    }

    public int getCurrentSize() {
        return currentSize;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public int getMaxSize() {
        return maxSize;
    }

    public Student[] getStudents() {
        return students;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void printLabinfo() {
        System.out.println("#################################");
        System.out.println("Teacher: " + teacherName);
        System.out.println("Time of class: " + dayOfWeek + "s");
        System.out.println("Capacity of class: " + maxSize);
        System.out.println("Size of class: " + currentSize);
        System.out.println("Average grades: " + avgGrade);
        System.out.println("#################################");
        for (int i = 0; i < currentSize; i++)
            students[i].printStudentInfo();
        System.out.println("#################################");
    }

    public void setAvgGrade(double avgGrade) {
        if (avgGrade >= 0 && avgGrade <= 20)
            this.avgGrade = avgGrade;
    }

    public void setCurrentSize(int currentSize) {
        if (currentSize >= 0 && currentSize < this.maxSize)
            this.currentSize = currentSize;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public void setMaxSize(int maxSize) {
        if (maxSize > 0)
            this.maxSize = maxSize;
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
}
