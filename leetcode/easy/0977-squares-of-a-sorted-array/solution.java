import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {

        // Create two lists
        List<Integer> neg = new ArrayList<>();
        List<Integer> pos = new ArrayList<>();

        // Separate negative and positive numbers
        for (int num : nums) {
            if (num < 0) {
                neg.add(num);
            } else {
                pos.add(num);
            }
        }

        // Square negative numbers
        for (int i = 0; i < neg.size(); i++) {
            neg.set(i, neg.get(i) * neg.get(i));
        }

        // Reverse negative list
        Collections.reverse(neg);

        // Square positive numbers
        for (int i = 0; i < pos.size(); i++) {
            pos.set(i, pos.get(i) * pos.get(i));
        }

        // Initialize pointers
        int i = 0;
        int j = 0;
        int id = 0;

        // Create result array
        int[] res = new int[nums.length];

        // Merge both sorted lists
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

        // Copy remaining negative elements
        while (i < neg.size()) {
            res[id] = neg.get(i);
            i++;
            id++;
        }

        // Copy remaining positive elements
        while (j < pos.size()) {
            res[id] = pos.get(j);
            j++;
            id++;
        }

        return res;
    }
}