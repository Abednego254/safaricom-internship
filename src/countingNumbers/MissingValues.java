package countingNumbers;

public class MissingValues {
    public static int solution(int[] A) {
        int N = A.length;

        boolean[] seen = new boolean[N + 1];

        for (int i = 0; i < N; i++) {
            int value = A[i];

            if (value > 0 && value <= N) {
                seen[value] = true;
            }
        }

        for (int i = 1; i <= N; i++) {
            if (!seen[i]) return i;
        }

        return N + 1;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[] { 1, 3, 6, 4, 1, 2}));
    }
}
