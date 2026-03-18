package countingNumbers;

import java.util.HashSet;

public class PermCheck {
    public static int solution(int[] A) {
        int N = A.length;

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            int value = A[i];

            if (value < 1 || value > N) {
                return 0;
            }
            set.add(value);
        }
        if (set.size() != N) return 0;

        return 1;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[] { 4, 3, 2 }));
        System.out.println(solution(new int[] { 4, 1, 3, 2, 5 }));

    }
}
