/*
 * CODILITY LESSON 5: Prefix Sums (CountDiv)
 * Problem: Write a function that, given three integers A, B and K, 
 * returns the number of integers within the range [A..B] that are divisible by K.
 * 
 * Optimal Solution (O(1) Time, O(1) Space)
 * Pure Math! No loops needed. 
 * The number of divisible integers from 0 to B is (B / K).
 * The number of divisible integers from 0 to A-1 is (A - 1) / K.
 * Math formula is: (B / K) - (A / K) + (if A is arbitrarily divisible, add 1)
 */
public class CountDiv {
    public static int solution(int A, int B, int K) {
        // If A itself is perfectly divisible by K, we need to add 1 to our total count.
        int offset = A % K == 0 ? 1 : 0;
        
        // Number of divisors up to B, minus number of divisors up to A
        return (B / K) - (A / K) + offset;
    }
    
    public static void main(String[] args) {
        System.out.println(solution(6, 11, 2)); // Output: 3
    }
}
