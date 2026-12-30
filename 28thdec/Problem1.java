import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();

        double charge = 0;
        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = 20 * 15 + (usage - 20) * 28;
        } else {
            charge = 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }

        double levy = 0;
        double total = charge;

        if (usage < 15) {
            total = Math.max(0, charge - 100);
        } else if (usage > 60) {
            levy = charge * 0.12;
            total = charge + levy;
        }

        //print sapartely
        System.out.println("Charge: " + charge);
        System.out.println("Levy: " + levy);    
        System.out.println("Total: " + total);
    }
}