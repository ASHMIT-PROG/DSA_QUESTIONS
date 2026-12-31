class Solution {
    public int maxSubarraySum(int[] arr, int k) {

        int n = arr.length;

        if (k <= 0 || n < k) return 0;

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        int low = 0;
        int high = k - 1;

        while (high < n - 1) {

            // Remove outgoing element
            windowSum -= arr[low];

            // Move both pointers
            low++;
            high++;

            // Add incoming element
            windowSum += arr[high];

            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
}