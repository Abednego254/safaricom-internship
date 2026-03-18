package prefixSums;

public class CountDiv {
    public static int solution(int A, int B, int K) {
        int offset = A % K == 0 ? 1 : 0;

        return (B / K) - (A / K) + offset;
    }

    public static void main(String[] args) {
        System.out.println(solution(6, 11, 2));
    }
}
