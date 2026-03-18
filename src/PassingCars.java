/*
 * CODILITY LESSON 5: Prefix Sums (PassingCars)
 * Problem: Count the number of passing cars on the road.
 * A non-empty array A represents cars. 0 represents a car traveling east, 1 represents a car traveling west.
 * The goal is to count passing cars (P, Q) where P < Q and A[P] = 0 and A[Q] = 1.
 * 
 * Optimal Solution (O(N) Time, O(1) Space)
 * Every time an Eastbound car (0) appears, it will eventually pass EVERY Westbound car (1) that comes after it.
 * We just keep a running count of Eastbound cars. Every time we see a Westbound car, we add the current Eastbound count.
 */
public class PassingCars {
    public static int solution(int[] A) {
        int pairs = 0; // Total pairs of passing cars
        int zeros = 0; // Running count of Eastbound cars seen so far
        
        for (int car : A) {
            if (car == 0) {
                zeros++; // Found a car traveling east
            } else if (car == 1) { // Found a car traveling west
                pairs += zeros; // It passes all previously seen east-traveling cars
                
                // The problem statement requires returning -1 if pairs exceeds 1,000,000,000
                if (pairs > 1_000_000_000) {
                    return -1;
                }
            }
        }
        
        return pairs;
    }
    
    public static void main(String[] args) {
        System.out.println(solution(new int[]{0, 1, 0, 1, 1})); // Output: 5
    }
}
