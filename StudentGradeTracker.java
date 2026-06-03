import java.util.*;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] grades = new int[n];
        int sum = 0, highest, lowest;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade of student " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
            sum += grades[i];
        }

        highest = grades[0];
        lowest = grades[0];

        for (int grade : grades) {
            if (grade > highest)
                highest = grade;
            if (grade < lowest)
                lowest = grade;
        }

        double average = (double) sum / n;

        System.out.println("\n----- Report -----");
        System.out.println("Average Grade: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
    }
}