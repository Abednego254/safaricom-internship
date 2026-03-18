import java.util.Arrays;

/*
 * CODILITY LESSON 4: Counting Elements (MaxCounters)
 * Problem: Calculate the values of counters after applying all alternating operations: 
 * increase counter by 1; set value of all counters to current maximum.
 * Array A represents consecutive operations.
 * 
 * Optimal Solution (O(N + M) Time, O(N) Space)
 * Instead of looping through all counters every time we hit a "max counter" operation (which causes O(N*M) Timeout),
 * we lazily evaluate. We keep track of a 'lastMax' value and only apply it individually if we touch that counter.
 * At the end, we do one final sweep to update any untouched counters.
 */
public class MaxCounters {
    public static int[] solution(int N, int[] A) {
        int[] counters = new int[N];
        int max = 0;          // Tracks the highest value among all counters right now
        int lastMax = 0;      // The "baseline" value that all counters should be at minimum

        for (int i = 0; i < A.length; i++) {
            if (A[i] <= N) { // Standard increment operation for a specific counter
                int index = A[i] - 1; // 0-indexed array
                
                // If this counter hasn't been updated since the last "max counter" operation, bump it up first
                counters[index] = Math.max(counters[index], lastMax) + 1;
                
                // Keep track of the highest value seen so far
                max = Math.max(max, counters[index]);
            } else if (A[i] == N + 1) { // "Max counter" operation triggered!
                // Don't loop the array! Just update our lazy evaluation variable.
                lastMax = max;
            }
        }

        // Final O(N) sweep to apply the lazy 'lastMax' to any counters that weren't touched after the last max operation
        for (int i = 0; i < N; i++) {
            counters[i] = Math.max(counters[i], lastMax);
        }

        return counters;
    }
    
    public static void main(String[] args) {
        int[] res = solution(5, new int[]{3, 4, 4, 6, 1, 4, 4});
        System.out.println(Arrays.toString(res)); // Output: [3, 2, 2, 4, 2]
    }
}
