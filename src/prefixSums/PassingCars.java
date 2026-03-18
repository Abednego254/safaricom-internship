package prefixSums;

public class PassingCars {
    public static int solution(int[] A) {
        int pairs = 0;
        int zeros = 0;

        for (int car : A) {
            if (car == 0) {
                zeros++;
            } else if (car == 1) {
                pairs += zeros;

                if (pairs > 1000000000) {
                    return -1;
                }
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[] { 0, 1, 0, 1, 1 }));
    }
}
