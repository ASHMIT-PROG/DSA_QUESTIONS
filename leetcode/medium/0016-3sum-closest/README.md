# 3Sum Closest

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` of length `n` and an integer `target`.

Find three integers at **distinct indices** in `nums` such that the sum is **closest** to `target`.

Return the sum of the three integers.

You may assume that each input would have **exactly** one solution.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-1,2,1,-4], target = 1
Output: 2
Explanation: The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).

```

 **Example 2:** 

```
Input: nums = [0,0,0], target = 1
Output: 0
Explanation: The sum that is closest to the target is 0. (0 + 0 + 0 = 0).

```

 

 **Constraints:** 

- `3 <= nums.length <= 500`
- `-1000 <= nums[i] <= 1000`
- `-104 <= target <= 104`

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 98.64%)  
**Memory:** 45.5 MB (beats 5.91%)  
**Submitted:** 2026-12-27T13:48:33.164Z  

```java
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        
        Arrays.sort(nums);// array ko sort kiya for 2 ptr
        int n = nums.length;

        int result_sum = nums[0]+nums[1]+nums[2]; // initial result sum taki baad me woh traverse ke sath update ho

        int min_diff = Integer.MAX_VALUE; // initially compare ke liye

        for (int i =0;i<n-2;i++){ // last ke 2 spaces leave krr diye for left and right ptr
            
            int left = i+1; 

            int right = n-1; // last position


            while(left<right){

                            int sum = nums[i]+nums[left]+nums[right]; 

                
                if(sum == target){
                    return target;
                }

                else if(sum<target){
                    left++;
                }

                else {
                    right--;
                }

                int diff_to_target = Math.abs(sum - target);

                if (diff_to_target<min_diff){
                        result_sum = sum; // hrr iteration me change hoga 

                        min_diff = diff_to_target; // same
                }




            }   

            









        }

        return result_sum;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/3sum-closest/)