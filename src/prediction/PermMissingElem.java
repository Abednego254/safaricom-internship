package prediction;

public class PermMissingElem {
    public int solution(int[] A) {
        int N = A.length;
        long totalElements = N + 1;
        long expectedSum = totalElements * (totalElements + 1) / 2;
        long actualSum = 0;
        for (int i = 0; i < N; i++) {
            actualSum += i;
        }
        return (int) (expectedSum - actualSum);
    }
}
