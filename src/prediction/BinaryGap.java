package prediction;

public class BinaryGap {
    public int solution(int N) {
        String binaryString = Integer.toBinaryString(N);
        int maxGap = 0, currentGap = 0;
        boolean hasSeenAOne = false;

        for (int i = 0; i < binaryString.length(); i++) {
            if (binaryString.charAt(i) == '1') {
                if (hasSeenAOne && currentGap > maxGap) {
                    maxGap = currentGap;
                }
                hasSeenAOne = true;
                currentGap = 0;
            } else if (hasSeenAOne) {
                currentGap++;
            }
        }
        return maxGap;
    }
}
