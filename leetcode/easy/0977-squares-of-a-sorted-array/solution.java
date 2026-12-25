
import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {

        List<Integer> neg = new ArrayList<>();
        List<Integer> pos = new ArrayList<>();

        // Step 1: Separate negative and non-negative numbers
        for (int num : nums) {
            if (num < 0) {
                neg.add(num);
            } else {
                pos.add(num);
            }
        }

        // Step 2: Square negative numbers
        for (int i = 0; i < neg.size(); i++) {
            neg.set(i, neg.get(i) * neg.get(i));
        }

        // Step 3: Reverse negative squared list
        Collections.reverse(neg);

        // Step 4: Square positive numbers
        for (int i = 0; i < pos.size(); i++) {
            pos.set(i, pos.get(i) * pos.get(i));
        }

        // Step 5: Merge both sorted lists
        int i = 0;
        int j = 0;
        int id = 0;

        int[] res = new int[nums.length];

        while (i < neg.size() && j < pos.size()) {

            if (neg.get(i) <= pos.get(j)) {
                res[id] = neg.get(i);
                i++;
            } else {
                res[id] = pos.get(j);
                j++;
            }

            id++;
        }

        // Step 6: Copy remaining negative elements
        while (i < neg.size()) {
            res[id] = neg.get(i);
            i++;
            id++;
        }

        // Step 7: Copy remaining positive elements
        while (j < pos.size()) {
            res[id] = pos.get(j);
            j++;
            id++;
        }

        return res;
    }
}
