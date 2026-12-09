import java.util.Scanner;

public class lab2_68429022 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        class Student {
            String name;
            double score;

            String calculateGrade() {
                if (score >= 80)
                    return "A";
                else if (score >= 70)
                    return "B";
                else if (score >= 60)
                    return "C";
                else if (score >= 50)
                    return "D";
                else
                    return "F";
            }
        }
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;
        System.out.println(student1.name + " grade is " + student1.calculateGrade());

        Student student2 = new Student();
        student2.name = "ego";
        student2.score = 59;
        System.out.println(student2.name + " grade is " + student2.calculateGrade());

        Student student3 = new Student();
        student3.name = "kori";
        student3.score = 75;
        System.out.println(student3.name + " grade is " + student3.calculateGrade());

    }
}