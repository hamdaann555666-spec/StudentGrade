package studentgrade;

import java.util.Scanner;

public class StudentGrade {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the student mark:");
        int mark = scan.nextInt();
        System.out.println("Student grade is " + getGrade(mark));
        scan.close();
    }

    /**
     * Calculates grade as follows:
     * A (90 - 100), B (80 - 89), F (< 80 or > 100)
     * @param mark Student mark
     * @return The grade based on the mark entered by user
     */
    public static String getGrade(int mark) {
        if (mark >= 90 && mark <= 100)
            return "A";
        else if (mark >= 80 && mark < 90)
            return "B";
        else
            return "F";
    }
}
