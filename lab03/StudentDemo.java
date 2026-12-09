import java.util.Scanner;

public class StudentDemo {

    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Alice";
        student.score = 85;
        String grade = student.calculateGrade();
        System.out.println(student.name + " grade is " + grade);

        // Student student2 = new Student();
        // student2.name = "ego";
        // student2.score = 59;
        // System.out.println(student2.name + " grade is " + student2.calculateGrade());

        // Student student3 = new Student();
        // student3.name = "kori";
        // student3.score = 75;
        // System.out.println(student3.name + " grade is " + student3.calculateGrade());

    }
}