public class problem2 {
    public static void main(String[] args) {
        int[] temps = {4, -15, 6, 9, 7, 11};
        boolean spike = false;

        for (int i = 0; i < temps.length; i++) {
            if (temps[i] < -10) {
                System.out.println("Skipped Glitch : " + temps[i]);
                continue;
            }
            if (temps[i] > 8) {
                System.out.println("Danger Spike Halted at Reading " + (i + 1)   );
                spike = true;
                break;
            }
        }

        if (!spike) {
            System.out.println("All Safe");
        }
    }
}