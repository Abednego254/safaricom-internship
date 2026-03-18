public class BinaryGapA {
    public static int solution(int N) {
        String binaryString = Integer.toBinaryString(N);
        int maxGap = 0, currentGap = 0;
        boolean hasStartedCounting = false;

        for(int i = 0; i < binaryString.length(); i++) {
            if(binaryString.charAt(i) == '1') {
                if (hasStartedCounting && currentGap > maxGap) {
                    maxGap = currentGap;
                }
                hasStartedCounting = true;
                currentGap = 0;
            } else if (hasStartedCounting) {
                currentGap++;
            }
        }
        return maxGap;
    }

    public static void main(String[] args) {
        System.out.println(solution(15));
    }
}
