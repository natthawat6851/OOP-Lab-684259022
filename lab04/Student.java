package lab04;

import java.lang.reflect.Method;

public class Student {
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

    // Method: Display student information
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
    }

}