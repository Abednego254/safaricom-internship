import java.util.HashSet;
import java.util.Set;

/* 
 * CODILITY LESSON 4: Elements (FrogRiverOne)
 * Problem: Find the earliest time when a frog can jump to the other side of a river.
 * The frog wants to get to position X. Leaves fall from a tree to the surface of the river. 
 * Array A represents the falling leaves, where A[K] represents the position where one leaf falls at time K.
 * 
 * Optimal Solution (O(N) Time, O(X) Space)
 * We use a HashSet to track unique leaf positions. 
 * When the size of our HashSet equals X, every position is covered!
 */
public class FrogRiverOne {
    public static int solution(int X, int[] A) {
        Set<Integer> leaves = new HashSet<>(); // Tracks unique positions where leaves have fallen
        
        for (int i = 0; i < A.length; i++) {
            if (A[i] <= X) { // Only care about leaves that fall within the river width X
                leaves.add(A[i]); 
                
                // If we've collected X unique leaves, a path is fully formed
                if (leaves.size() == X) {
                    return i; // i is the current time (index)
                }
            }
        }
        return -1; // If the frog can never cross
    }
    
    public static void main(String[] args) {
        System.out.println(solution(5, new int[]{1, 3, 1, 4, 2, 3, 5, 4})); // Output: 6
    }
}
