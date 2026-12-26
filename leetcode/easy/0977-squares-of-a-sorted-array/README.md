# Squares of a Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` sorted in **non-decreasing** order, return *an array of **the squares of each number** sorted in non-decreasing order*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].

```

 **Example 2:** 

```
Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]

```

 

 **Constraints:** 

- `1 <= nums.length <= 104`
- `-104 <= nums[i] <= 104`
- `nums` is sorted in **non-decreasing** order.

 

 **Follow up:** Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 41.78%)  
**Memory:** 47.7 MB (beats 15.99%)  
**Submitted:** 2026-12-26T10:44:18.973Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/squares-of-a-sorted-array/)