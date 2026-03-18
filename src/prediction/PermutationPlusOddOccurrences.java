package prediction;

public class PermutationPlusOddOccurrences {

    public static int solution(int[] A) {
        int N = A.length;

        boolean[] seen = new boolean[N + 1];

        for (int i : A) {
            if (i < 1 || i > N) {
                return 0;
            }

            if (seen[i]) {
                return 0;
            }
            seen[i] = true;
        }
        return 1;
    }
}
