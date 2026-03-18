import java.util.Arrays;
public class TestAllEdgeCases {
    public static void main(String[] args) {
        System.out.println("Verify FrogRiverOne: " + FrogRiverOne.solution(5, new int[]{1,3,1,4,2,3,5,4}));
        System.out.println("Verify FrogRiverOne Edge: " + FrogRiverOne.solution(2, new int[]{2,2,2,2}));
        
        System.out.println("Verify MaxCounters: " + Arrays.toString(MaxCounters.solution(5, new int[]{3,4,4,6,1,4,4})));
        System.out.println("Verify MaxCounters Edge: " + Arrays.toString(MaxCounters.solution(1, new int[]{2})));
        
        System.out.println("Verify PassingCars: " + PassingCars.solution(new int[]{0,1,0,1,1}));
        System.out.println("Verify PassingCars Edge: " + PassingCars.solution(new int[]{1,1,1,0,0,0}));
        
        System.out.println("Verify CountDiv: " + CountDiv.solution(6, 11, 2));
        System.out.println("Verify CountDiv Edge: " + CountDiv.solution(0, 0, 11));
        
        System.out.println("Verify Distinct: " + Distinct.solution(new int[]{2,1,1,2,3,1}));
        System.out.println("Verify Distinct Edge: " + Distinct.solution(new int[]{}));
        
        System.out.println("Verify Brackets: " + Brackets.solution("{[()()]}"));
        System.out.println("Verify Brackets Edge: " + Brackets.solution("([)()]"));
        
        System.out.println("Verify Dominator: " + Dominator.solution(new int[]{3,4,3,2,3,-1,3,3}));
        System.out.println("Verify Dominator Edge: " + Dominator.solution(new int[]{1,2,3}));
        
        System.out.println("Verify CountFactors: " + CountFactors.solution(24));
        System.out.println("Verify CountFactors Edge: " + CountFactors.solution(1));
    }
}
