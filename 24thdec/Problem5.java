public class Problem5 {
    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};

        int current = profits[0];
        int best = profits[0];

        for (int i = 1; i < profits.length; i++) {
            current = Math.max(profits[i], current + profits[i]);
            best = Math.max(best, current);
        }

        System.out.println("Best Unbroken Streak Total: " + best);
    }
}