# Number of Good Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `nums`, return *the number of **good pairs***.

A pair `(i, j)` is called *good* if `nums[i] == nums[j]` and `i` < `j`.

 

Original
Java
 **Example 1:** 

```
Input:
int[] nums = new int[]{1, 2, 3, 1, 1, 3};
Output: 4
Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.

```

 **Example 2:** 

```
Input:
int[] nums = new int[]{1, 1, 1, 1};
Output: 6
Explanation: Each pair in the array are good.

```

 **Example 3:** 

```
Input:
int[] nums = new int[]{1, 2, 3};
Output: 0

```

 

 **Constraints:** 

- `1 <= nums.length <= 100`
- `1 <= nums[i] <= 100`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 0.89%)  
**Memory:** 42.3 MB (beats 56.94%)  
**Submitted:** 2026-12-26T13:13:17.462Z  

```java
class Solution {
    public int numIdenticalPairs(int[] nums) {
        // 2 ptr 
        Arrays.sort(nums);
        int i = 0;
        int count = 0;
        for (int j=1;j<nums.length;j++){
            if(nums[i]==nums[j]){
                count = count+(j-i);
        
                    }
                    else{
                        i=j;
                    }
        }
        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-good-pairs/)