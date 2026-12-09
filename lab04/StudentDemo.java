package lab04;

public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Alice";
        student.score = 85;
        String grade = student.calculateGrade();
        student.displayInfo();

        Student student2 = new Student();
        student2.name = "ego";
        student2.score = 59;
        student.displayInfo();

        Student student3 = new Student();
        student3.name = "kori";
        student3.score = 75;
        student.displayInfo();

    }
}