import java.util.Scanner;

public class StudentGradesTwoD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        double[][] marks = new double[n][3]; // [physics, chemistry, maths]
        double[] percentages = new double[n];
        char[] grades = new char[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Physics, Chemistry, Maths marks for student " + (i + 1) + ": ");
            double p = scanner.nextDouble();
            double c = scanner.nextDouble();
            double m = scanner.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Enter positive values again.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;

            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            grades[i] = getGrade(percentages[i]);
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("Student %d -> P: %.1f, C: %.1f, M: %.1f, %%: %.2f, Grade: %c%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }

        scanner.close();
    }

    private static char getGrade(double percentage) {
        if (percentage >= 80) return 'A';
        if (percentage >= 70) return 'B';
        if (percentage >= 60) return 'C';
        if (percentage >= 50) return 'D';
        return 'F';
    }
}