public class Main {
    
    public static void main(String[] args) {
     
        Student std1 = new Student("Hossain", "Fazel", "40532085");
        Student std2 = new Student("Ali", "Shokri", "40531985");


        std1.setGrade(17.5);
        std2.setGrade(12);

        std1.printStudentInfo();
        std2.printStudentInfo();
    }
}
