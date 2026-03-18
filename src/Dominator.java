/*
 * CODILITY LESSON 8: Leader (Dominator)
 * Problem: Find an index of an array such that its value occurs at more than half of indices in the array.
 * 
 * Optimal Solution (O(N) Time, O(1) Space)
 * This uses the "Boyer-Moore Majority Vote Algorithm".
 * We assume the first number is the leader. If we see a different number, they "battle" and cancel each other out (size--).
 * If size drops to 0, the next number becomes the new leader candidate.
 * The true dominator will ALWAYS survive this battle because it appears more than N/2 times!
 */
public class Dominator {
    public static int solution(int[] A) {
        if (A.length == 0) return -1;
        
        int size = 0;
        int value = -1;
        
        // Step 1: Find candidate for dominator using cancellation
        for (int num : A) {
            if (size == 0) {
                size++;
                value = num; // We have a new candidate
            } else {
                if (value != num) {
                    size--; // A different number appeared, cancel out one of our candidate votes
                } else {
                    size++; // The same number appeared, strengthen the candidate
                }
            }
        }
        
        // Step 2: Verify candidate actually appears more than N/2 times
        int count = 0;
        int candidateIndex = -1;
        for (int i = 0; i < A.length; i++) {
            if (A[i] == value) {
                count++;
                candidateIndex = i; // Save any valid index where the dominator appears
            }
        }
        
        if (count > A.length / 2) return candidateIndex;
        
        return -1; // No dominator found
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{3, 4, 3, 2, 3, -1, 3, 3})); // Output: 0 (or 2,4,6,7)
    }
}
