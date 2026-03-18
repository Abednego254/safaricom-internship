public class TapeEquilibrium {
    public static int solution(int[] A) {
        long totalSum = 0;
        for (int i = 0; i < A.length; i++) {
            totalSum += A[i];
        }

        long leftSum = 0;
        long rightSum = totalSum;
        long minimalDifference = Integer.MAX_VALUE;

        for (int p = 1; p < A.length; p++) {
            leftSum += A[p - 1];
            rightSum -= A[p - 1];

            long difference = Math.abs(leftSum - rightSum);
            if (difference < minimalDifference) minimalDifference = difference;
        }

        return (int) minimalDifference;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[] { 3, 1, 2, 4, 3 }));
    }
}
