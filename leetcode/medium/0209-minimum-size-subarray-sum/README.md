# Minimum Size Subarray Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of positive integers `nums` and a positive integer `target`, return *the **minimal length** of a **subarray** whose sum is greater than or equal to* `target`. If there is no such subarray, return `0` instead.

 

Original
Java
 **Example 1:** 

```
Input:
int target = 7;
int[] nums = new int[]{2, 3, 1, 2, 4, 3};
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

```

 **Example 2:** 

```
Input:
int target = 4;
int[] nums = new int[]{1, 4, 4};
Output: 1

```

 **Example 3:** 

```
Input:
int target = 11;
int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};
Output: 0

```

 

 **Constraints:** 

- `1 <= target <= 109`
- `1 <= nums.length <= 105`
- `1 <= nums[i] <= 104`

 

 **Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.86%)  
**Memory:** 68.1 MB (beats 96.27%)  
**Submitted:** 2026-12-31T11:33:30.261Z  

```java
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int low  = 0;
       int high = 0;
       int sum = 0;
       int res = Integer.MAX_VALUE;
       int n = nums.length;
       while(high<n){

        sum = sum + nums[high];// pehle sum ko cal kiya 
            while(sum>=target){
                
                int len = high-low+1;// Iska kaam hai current sliding window mein kitne elements hain, unki length calculate karna.
                
                res = Math.min(res,len); // minimum window size lena hai

                sum = sum - nums[low]; // fire karte gaye matlab remove karte gaye jab tak min window size naa milee
                low++;



            }
            high++;
       } 
       if(res == Integer.MAX_VALUE){
        return 0;
       }
       else{
        return res;
       }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-size-subarray-sum/)