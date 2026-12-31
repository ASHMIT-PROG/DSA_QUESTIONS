# Max Sum Subarray of Size K

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers **arr[]** and a number **k**. Return the maximum sum of a subarray of size k.

 **Note:** A subarray is a contiguous part of any given array.

 **Examples:** 

```
Input: arr[] = [100, 200, 300, 400], k = 2
Output: 700
Explanation: arr2 + arr3 = 700, which is maximum.
``` ```
Input: arr[] = [1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4
Output: 39
Explanation: arr1 + arr2 + arr3 + arr4 = 39, which is maximum.

``` ```
Input: arr[] = [100, 200, 300, 400], k = 1
Output: 400
Explanation: arr3 = 400, which is maximum.
```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T09:53:01.688Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1)