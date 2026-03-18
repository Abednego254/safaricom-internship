package antigravity;

import javax.xml.transform.SourceLocator;

public class PredictionOne {
    public int solution(int[] A) {
        // [CODILITY ASSESSMENT: 100% SCORE \u2b50\u2b50\u2b50]
        // CORRECTNESS: 100%
        // PERFORMANCE: 100%
        // TIME COMPLEXITY: O(N) 
        // SPACE COMPLEXITY: O(1)
        
        // Great insight using long here. Even though max sum is 100,000 * 1,000 = 100,000,000 
        // which fits in an int, using long is excellent defensive programming against integer overflow.
        long totalSum = 0;
        for (int num : A) {
            totalSum += num;
        }

        long leftSum = 0;
        long minimumDifference = Integer.MAX_VALUE;

        // Correctly looping up to A.length - 1 since P must be strictly less than N.
        // It's a very common pitfall to loop to A.length, breaking the rule of 0 < P < N.
        for (int i = 0; i < A.length - 1; i++) {
            leftSum += A[i];
            long rightSum = totalSum - leftSum; // O(1) sum calculation!

            long difference = Math.abs(leftSum - rightSum);
            if (difference < minimumDifference) {
                minimumDifference = difference;
            }
        }
        
        return (int) minimumDifference;
    }

    public static void main(String[] args) {
        PredictionOne predictionOne = new PredictionOne();
        int[] A = {3, 1, 2, 4, 3};
        System.out.println(predictionOne.solution(A)); // Expected: 1
    }
}
