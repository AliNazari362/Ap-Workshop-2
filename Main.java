public class Main {

    public static void main(String[] args) {

        Student std1 = new Student("Hossain", "Fazel", "40532085");
        Student std2 = new Student("Ali", "Shokri", "40531985");

        std1.setGrade(17.5);
        std2.setGrade(12);

        std1.printStudentInfo();
        std2.printStudentInfo();

        System.out.println("");

        Student std1Lab = new Student("James", "Gosling", "0987654");
        std1Lab.setGrade(18);
        std1Lab.printStudentInfo();

        Student std2Lab = new Student("Dennis", "Richie", "1234567");
        std2Lab.setGrade(17.5);
        std2Lab.printStudentInfo();

        Student std3Lab = new Student("Linus", "Torvalds", "0856321");
        std3Lab.setGrade(20);
        std3Lab.printStudentInfo();

        System.out.println("");

        Lab networkLab = new Lab("Mr.Smith", "Monday", 30);
        
        networkLab.enrollStudent(std1Lab);
        networkLab.enrollStudent(std2Lab);
        networkLab.enrollStudent(std3Lab);

        networkLab.calAvg();
        networkLab.printLabinfo();
    }
}
