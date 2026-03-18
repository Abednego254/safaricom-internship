import java.util.HashMap;
import java.util.HashSet;

public class SmallestFirstPositiveInteger {

    public static int solution(int[] A) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : A) {
            if (num > 0) set.add(num);
        }

        int smallestNumber = 1;
        while (set.contains(smallestNumber)) {
            smallestNumber++;
        }
        return smallestNumber;
    }

    public static void main(String[] args) {
        int[] A = { 1,4,6,3,2 };
        System.out.println(solution(A));
    }
}
