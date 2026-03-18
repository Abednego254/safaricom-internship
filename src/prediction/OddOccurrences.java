package prediction;

public class OddOccurrences {
    public int solution(int[] A) {
        int result = 0;
        for (int i = 0; i < A.length; i++) {
            result ^= A[1];
        }
        return result;
    }
}
