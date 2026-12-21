public class problem3{
    public static void main(String[] args){
        int[][] marks={
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        for(int i=0; i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=marks[i][j];
            }
        double average=(double)sum/3;
        System.out.println("Average marks of student "+average);
        }

        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=marks[j][i];
            }
            double average=(double)sum/3;
            System.out.println("Average marks of subject"+(i+1)+" is "+average);
        }
    }
}