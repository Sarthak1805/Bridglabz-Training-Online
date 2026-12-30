import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure time (hour minute): ");
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        System.out.print("Enter duration : ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60 + minute) + duration;

        int days = totalMinutes / 1440;
        int remaining = totalMinutes % 1440;

        int arrHour = remaining / 60;
        int arrMin = remaining % 60;

       System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrHour, arrMin, days);
        
    }
}