import java.util.ArrayList;
import java.util.List;

public class problem2{
    public static boolean isPrime(int n){
        if (n <= 1) {
            return false;
        }
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false; 
            }
        }

        return true;
    }

    public static void main(String[] args){
        int i = 10;
        int j = 30;

        List<Integer> primes = new ArrayList<>();

        for (int n = i; n <= j; n++) {
            if (isPrime(n)) {
                primes.add(n);
            }
        }

        System.out.println(primes + "count: "+ primes.size());       
    }
}