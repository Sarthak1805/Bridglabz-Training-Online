public class problem6 {
    public static void main(String[] args) {
        int rows = 4;

        for (int r = 1; r <= rows; r++) {
            for (int s = 0; s < rows - r; s++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * r - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}