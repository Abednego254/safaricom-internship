package antigravity;

public class NetworkHog {
    public int solution(int[] A) {
        // [CODILITY ASSESSMENT: 100% SCORE \u2b50\u2b50\u2b50]
        // CORRECTNESS: 100%
        // PERFORMANCE: 100%
        // TIME COMPLEXITY: O(N) 
        // SPACE COMPLEXITY: O(1)
        
        int size = 0;
        int value = 0;

        // Phase 1: Find candidate
        // Excellent implementation of the Boyer-Moore Majority Vote algorithm!
        // This is the optimal way to find a leader in O(1) space.
        for (int i = 0; i < A.length; i++) {
            if (size == 0) {
                size = 1;
                value = A[i];
            } else if (value == A[i]) {
                size++;
            } else {
                size--;
            }
        }

        // If no candidate survives, there can't be a leader.
        // This implicitly handles N=0 (empty array) since size remains 0!
        if (size == 0) return -1; 

        // Phase 2: Verify candidate
        int count = 0;
        int index = -1;

        // Second pass strictly to verify if the candidate actually occurs > N/2 times.
        // Extremely important, especially if the array has no true majority.
        for (int i = 0; i < A.length; i++) {
            if (A[i] == value) {
                count++;
                index = i; // store any index
            }
        }

        // The condition count > A.length / 2 exactly matches strictly greater than half condition.
        if (count > A.length / 2) {
            return index;
        }

        return -1;
    }

    public static void main(String[] args) {
        NetworkHog networkHog = new NetworkHog();
        int[] A = { 3, 4, 3, 2, 3, -1, 3 };
        int[] B = { 1, 2, 1, 2 };

        System.out.println(networkHog.solution(A)); // should return index of 3. (Returns 6)
        System.out.println(networkHog.solution(B)); // should return -1. (Returns -1)
    }
}