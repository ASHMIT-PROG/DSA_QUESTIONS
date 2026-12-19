# Two Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of integers `nums` and an integer `target`, return *indices of the two numbers such that they add up to `target`*.

You may assume that each input would have ***exactly *one solution**, and you may not use the* same* element twice.

You can return the answer in any order.

 

Original
Java
 **Example 1:** 

 **Input:** 
int[] nums = new int[]{2, 7, 11, 15};
int target = 9;

 **Output:** `[0,1]`

 **Explanation:** 

The sum of `nums[0]` and `nums[1]` is `2 + 7 = 9`, which equals the target. Therefore, the indices `[0, 1]` are returned.

 **Example 2:** 

 **Input:** 
int[] nums = new int[]{3, 2, 4};
int target = 6;

 **Output:** `[1,2]`

 **Explanation:** 

The sum of `nums[1]` and `nums[2]` is `2 + 4 = 6`, which equals the target. Therefore, the indices `[1, 2]` are returned.

 **Example 3:** 

 **Input:** 
int[] nums = new int[]{3, 3};
int target = 6;

 **Output:** `[0,1]`

 **Explanation:** 

The sum of `nums[0]` and `nums[1]` is `3 + 3 = 6`, which equals the target. Therefore, the indices `[0, 1]` are returned.

 

 **Constraints:** 

- `2 <= nums.length <= 104`
- `-109 <= nums[i] <= 109`
- `-109 <= target <= 109`
- **Only one valid answer exists.** 

 

 **Follow-up:** Can you come up with an algorithm that is less than `O(n2)` time complexity?

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 43.37%)  
**Memory:** 46.3 MB (beats 81.43%)  
**Submitted:** 2026-12-19T12:12:19.054Z  

```java
import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        // Step 1: Store original indices
        int[][] arr = new int[nums.length][2];

        for (int i = 0; i < nums.length; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // Step 2: Sort according to values
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 3: Initialize two pointers
        int left = 0;
        int right = arr.length - 1;

        // Step 4: Two pointer traversal
        while (left < right) {

            int sum = arr[left][0] + arr[right][0];

            if (sum == target) {
                return new int[]{arr[left][1], arr[right][1]};
            }

            else if (sum < target) {
                left++;
            }

            else {
                right--;
            }
        }

        return new int[]{};
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/two-sum/)