import java.util.Arrays;
public class TestMaxCounters {
    public static void main(String[] args) {
        MaxCounters m = new MaxCounters();
        System.out.println(Arrays.toString(m.solution(5, new int[]{3, 4, 4, 6, 1, 4, 4})));
        System.out.println(Arrays.toString(m.solution(1, new int[]{2})));
        System.out.println(Arrays.toString(m.solution(1, new int[]{1})));
    }
}
