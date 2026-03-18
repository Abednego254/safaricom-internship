package prediction;

public class TapeEquilibriumOne {

    public int solution(int[] A) {
        long totalSum = 0;
        for (int i = 0; i < A.length; i++) {
            totalSum += A[i];
        }
        long leftSum = 0, rightSum = totalSum;
        long minimumDifference = Integer.MAX_VALUE;
        for (int p = 1; p < A.length; p++) {
            leftSum += A[p - 1];
            rightSum -= A[p - 1];
            long difference = Math.abs(leftSum - rightSum);
            if (difference < minimumDifference) minimumDifference = difference;
        }
        return (int) minimumDifference;
    }
}
