import java.util.Scanner;

public class BmiTwoD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = scanner.nextInt();

        double[][] personData = new double[number][3]; // [weight, heightCm, bmi]
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            double weight;
            double heightCm;

            do {
                System.out.print("Enter positive weight (kg) for person " + (i + 1) + ": ");
                weight = scanner.nextDouble();
            } while (weight <= 0);

            do {
                System.out.print("Enter positive height (cm) for person " + (i + 1) + ": ");
                heightCm = scanner.nextDouble();
            } while (heightCm <= 0);

            double heightM = heightCm / 100.0;
            double bmi = weight / (heightM * heightM);

            personData[i][0] = weight;
            personData[i][1] = heightCm;
            personData[i][2] = bmi;

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi < 30.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.printf("Person %d -> Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        scanner.close();
    }
}