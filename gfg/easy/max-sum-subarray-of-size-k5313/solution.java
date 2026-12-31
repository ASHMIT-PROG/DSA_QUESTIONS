class Solution {
    public int maxSubarraySum(int[] arr, int k) {

        int n = arr.length;

        // Invalid input conditions
        if (arr == null || k <= 0 || n < k) {
            return 0;
        }

        int windowSum = 0;
        int maxSum = Integer.MIN_VALUE;

        // Step 1: Calculate sum of first k elements
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        // Step 2: Slide the window
        for (int i = k; i < n; i++) {

            // Remove outgoing element and add incoming element
            windowSum = windowSum + arr[i] - arr[i - k];

            // Update maximum sum
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
}