/*
 * CODILITY LESSON 10: Prime and Composite Numbers (CountFactors)
 * Problem: Count the number of positive divisors of integer N.
 * 
 * Optimal Solution (O(sqrt(N)) Time, O(1) Space)
 * We do not need to check all numbers from 1 to N. We only need to check up to the square root of N.
 * This is because divisors always come in pairs (e.g., if N=24, 2 * 12 = 24. We don't need to check 12
 * if we already found 2!). By finding one divisor under the square root, we automatically "find" its partner.
 */
public class CountFactors {
    public static int solution(int N) {
        int factors = 0;
        long nLong = (long) N; // Cast to long to prevent overflow during squaring
        
        long i = 1;

        // Loop only up to the square root of N (where i * i < N)
        while (i * i < nLong) {
            if (nLong % i == 0) {
                factors += 2; // We found a pair of factors! (i and N/i)
            }
            i++;
        }
        
        // If it's a perfect square (like 36), the square root (6) doesn't have a distinct partner.
        // It pairs with itself, so we only add 1 to the count, not 2.
        if (i * i == nLong) {
            factors++;
        }
        
        return factors;
    }

    public static void main(String[] args) {
        System.out.println(solution(24)); // Output: 8
    }
}
