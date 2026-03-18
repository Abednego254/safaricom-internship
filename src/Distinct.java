import java.util.Arrays;

/*
 * CODILITY LESSON 6: Sorting (Distinct)
 * Problem: Compute number of distinct values in an array.
 * 
 * Optimal Solution (O(N log N) Time, O(1) Space)
 * Rather than using a HashSet (which has O(N) space and O(N) time but can have hash collisions),
 * we first SORT the array. Once sorted, all identical numbers are placed right next to each other.
 * We can then just loop through once and count how many times a number is different from the one before it.
 */
public class Distinct {
    public static int solution(int[] A) {
        if (A.length == 0) return 0; // Empty array has 0 distinct values
        
        Arrays.sort(A); // Sort array O(N log N) time complexity
        
        int distinct = 1; // At least one distinct element (the very first one)

        for (int i = 1; i < A.length; i++) {
            if (A[i] != A[i - 1]) { // If this value is different than the previous one
                distinct++;         // We found a new unique number!
            }
        }

        return distinct;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{2, 1, 1, 2, 3, 1})); // Output: 3
    }
}
