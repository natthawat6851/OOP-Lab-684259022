import java.util.Scanner;

public class Lab1_684259022 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IO.print("enter you name : ");
        String name = scanner.nextLine();

        IO.print("enter you Midterm score : ");
        int midTerm = scanner.nextInt();

        IO.print("enter you Finalterm score : ");
        int finalTerm = scanner.nextInt();

        IO.print("enter you Accumulated score : ");
        int accumulated = scanner.nextInt();

        int sumScore = midTerm + finalTerm + accumulated;
        IO.println("Score : " + sumScore);
        String grade;
        if (sumScore >= 80) {
            grade = "A";
        } else if (sumScore >= 70) {
            grade = "B";
        } else if (sumScore >= 60) {
            grade = "C";
        } else if (sumScore >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        IO.println(name + " grade is " + grade);
    }
}