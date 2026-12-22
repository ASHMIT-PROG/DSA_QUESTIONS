
import java.util.ArrayList;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = 0;
        int j = 0;

        ArrayList<Integer> list = new ArrayList<>();

        // Compare both arrays
        while (i < m && j < n) {

            if (nums1[i] <= nums2[j]) {

                list.add(nums1[i]);
                i++;

            } else {

                list.add(nums2[j]);
                j++;

            }
        }

        // Remaining elements of nums1
        while (i < m) {
            list.add(nums1[i]);
            i++;
        }

        // Remaining elements of nums2
        while (j < n) {
            list.add(nums2[j]);
            j++;
        }

        // Copy ArrayList back into nums1 coz question told
        for (int k = 0; k < list.size(); k++) {
            nums1[k] = list.get(k);
        }
    }
}
