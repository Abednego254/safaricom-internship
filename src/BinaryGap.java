public class BinaryGap {
    public static int solution(int N) {
        String binaryString = Integer.toBinaryString(N);
            int maxGap = 0, currentGap = 0;
            boolean hasStartedCounting = false;

            for (int i = 0; i < binaryString.length(); i++) {
                if (binaryString.charAt(i) == '1') {
                    if (hasStartedCounting && currentGap > maxGap) {
                        maxGap = currentGap;
                    }
                    currentGap = 0;
                    hasStartedCounting = true;

                } else if (hasStartedCounting) currentGap++;
            }
            return maxGap;
    }

    public static void main(String[] args) {
        System.out.println(solution(9));
    }
}
