# Running Sum of 1d Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums`. We define a running sum of an array as `runningSum[i] = sum(nums[0]…nums[i])`.

Return the running sum of `nums`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3,4]
Output: [1,3,6,10]
Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
```

 **Example 2:** 

```
Input: nums = [1,1,1,1,1]
Output: [1,2,3,4,5]
Explanation: Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].
```

 **Example 3:** 

```
Input: nums = [3,1,2,10,1]
Output: [3,4,6,16,17]

```

 

 **Constraints:** 

- `1 <= nums.length <= 1000`
- `-10^6 <= nums[i] <= 10^6`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 4.41%)  
**Memory:** 43.9 MB (beats 31.44%)  
**Submitted:** 2026-12-26T12:37:39.595Z  

```java
class Solution {
    public int[] runningSum(int[] nums) {
        
        int sum =0;
        ArrayList<Integer>list = new ArrayList <>();
        for (int j=0;j<nums.length;j++){
            sum = sum + nums[j];
            list.add(sum);
        }
        int [] result = new int [list.size()];
        for (int k = 0;k<list.size();k++){
            result[k] = list.get(k);

        }
        return result;
        





    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/running-sum-of-1d-array/)