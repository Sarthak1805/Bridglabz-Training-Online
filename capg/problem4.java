import java.util.Scanner;

public class problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().charAt(0);
        double temp = sc.nextDouble();

        String mode = "";
        double targetTemp = 0;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22.0;
            } else if (temp >= 23) {
                mode = "Eco Cool";
                targetTemp = 24.0;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else if (season == 'W') {
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 22.0;
            } else if (temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20.0;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Mode: " + mode);
        System.out.printf("target temperature:"+ targetTemp + "°C");
    }
}