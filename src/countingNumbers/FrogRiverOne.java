package countingNumbers;

import java.util.HashSet;
import java.util.Set;

public class FrogRiverOne {
    public static int solution(int X, int[] A) {
        Set<Integer> leaves = new HashSet<>();
        for (int i = 0; i < A.length; i++) {
            if (A[i] >= 1 && A[i] <= X) {
                leaves.add(A[i]);
                if (leaves.size() == X) {
                    return i;
                }
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(solution(5, new int[] { 1, 3, 1, 4, 2, 3, 5, 4 }));
    }
}
