import java.util.Scanner;

public class problem8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Time: ");
        String[] parts = sc.next().trim().split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = Math.abs(hourAngle - minuteAngle);

        double angle;
        if (diff > 180.0) {
            angle = 360.0 - diff;
        }
        else {
        angle = diff;
        }
        System.out.println("Angle between hour and minute hands: " + angle + " degrees");
    }
}