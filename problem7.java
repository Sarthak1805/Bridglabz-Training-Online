import java.util.Scanner;

public class problem7{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Zone : ");
        char zone = Character.toUpperCase(scanner.next().trim().charAt(0));

        System.out.print("Enter Weight: ");
        double weight = scanner.nextDouble();

        System.out.print(" Hazardous or not: ");
        boolean isHazardous = scanner.nextBoolean();

        System.out.print("prior or not: ");
        boolean isPriority = scanner.nextBoolean();

        double zoneRate = 0.0;
        if (zone == 'N') {
            zoneRate = 12.0;
        } else if (zone == 'S') {
            zoneRate = 15.0;
        } else if (zone == 'E') {
            zoneRate = 18.0;
        } else if (zone == 'W') {
            zoneRate = 14.0;
        } else {
            System.out.println("Invaild zone");
            scanner.close();
            return;
        }

        double zoneBaseCharge = weight * zoneRate;
        System.out.println("Zone Base Charge: " + zoneBaseCharge);

        double heavyFee = 0.0;
        if (weight > 50.0) {
            heavyFee = zoneBaseCharge * 0.10;
        }
        System.out.println("Heavy Fee: " + heavyFee);

        double hazardEscortFee = 0.0;
        if (isHazardous) {
            hazardEscortFee = 500.0;
        }

        double subtotal = zoneBaseCharge + heavyFee + hazardEscortFee;
        System.out.println("Subtotal: " + subtotal);

        double priorityTotal = subtotal;
        if (isPriority) {
            priorityTotal = subtotal * 1.25;
        }
        System.out.println("Priority Total: " + priorityTotal);

    }
}