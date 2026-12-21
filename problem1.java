public class problem1
{
    public static void main(String[] args) {
        int[]  units ={180, 220, 195, 310, 275, 200};
        int sum=0;
        int peak=units[0];
        int peakmonth=1;
        for(int i=0; i<units.length; i++){
            sum+=units[i];
            if(units[i]>peak){
                peak=units[i];
                peakmonth=i+1;
            }
        }
        double average=(double)sum/units.length;
        System.out.println("average"+average);
        System.out.println("peak month"+peakmonth);
        
        int above_avg_count=0;
        for(int i=0; i<units.length;i++){
            if(units[i]>average){
                above_avg_count++;
            }
        }
        System.out.println("No. above average months "+ above_avg_count);
    }
}