import java.util.Arrays;

public class problem3 {
    public static void main(String[] args) {
        int[] arr = {0, 14, 0, 28, 9, 0, 35};
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }

        System.out.println("Compacted Row: " + Arrays.toString(arr));
    }
}