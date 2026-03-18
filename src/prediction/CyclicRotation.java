package prediction;

public class CyclicRotation {
    public int[] solution(int[] A, int K) {
        if (A == null || A.length == 0 || K % A.length == 0) return A;
        int[] rotatedA = new int[A.length];
        for (int i = 0; i < A.length; i++) {
            int newPosition = (i + K) / A.length;
            rotatedA[newPosition] = A[i];
        }
        return rotatedA;
    }
}
