public class OddOccurrencesInArray {
    public static int solution(int[] A) {
        int result = 0;

        for (int i = 0; i < A.length; i++) {
            result ^= A[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] A = new int[] {9, 7, 9, 7, 6, 9, 9};
        System.out.println(solution(A));
    }
}
