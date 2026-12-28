import java.util.Scanner;   
public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("type of room?");
        char room = sc.next().charAt(0);

        System.out.println("number of nights?");
        int nights = sc.nextInt();
        
        System.out.println("is it peak season?");
        boolean isPeak = sc.nextBoolean(); 

        System.out.println("is it weekend?");    
        boolean isWeekend = sc.nextBoolean();  

        System.out.println("is breakfast?"); 
        boolean hasBreakfast = sc.nextBoolean();

        double nightlyRate = 0;


        if (room == 'S') {
            nightlyRate = 2500;
        }
        else if (room == 'D') {
            nightlyRate = 4000;
        } 
        else if (room == 'U') {
            nightlyRate = 7000;
        }



        if (isPeak) {
            nightlyRate += nightlyRate * 0.25;
        }
        if (isWeekend) {
            nightlyRate += 500;
        }
        if (hasBreakfast) {
            nightlyRate += 350;
        }

        double totalrate = nightlyRate * nights;
        System.out.println("nightly rate: " + nightlyRate);
        System.out.println("total rate: " + totalrate);
    }
    
}