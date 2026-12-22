# Remove Duplicates from Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

- Modify `nums` **in-place** so that its first `k` elements contain each distinct value exactly once, in sorted order.
- Return `k`.

Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

 **Custom Judge:** 

The judge will test your solution with the following code:

```
int[] nums = [...]; // Input array
int[] expectedNums = [...]; // The expected answer with correct length

int k = removeDuplicates(nums); // Calls your implementation

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}

```

If all assertions pass, then your solution will be **accepted**.

 

Original
Java
 **Example 1:** 

```
Input:
int[] nums = new int[]{1, 1, 2};
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).

```

 **Example 2:** 

```
Input:
int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).

```

 

 **Constraints:** 

- `1 <= nums.length <= 3 * 104`
- `-100 <= nums[i] <= 100`
- `nums` is sorted in **non-decreasing** order.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.70%)  
**Memory:** 46.3 MB (beats 21.77%)  
**Submitted:** 2026-12-22T19:56:21.915Z  

```java
class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0; // left pointer at 0 index
        if(nums.length==0){// check kiya ki array empty toh nahi
            return 0; // if empty no elements 
        }

        for (int right =1;right<=nums.length-1;right++){// right pointer initially just left ke baad
        //nums.length-1 = aakhri element tak
        if(nums[left]!=nums[right]){
            left++;
            nums[left]=nums[right];//updatation statement

        }
        
        
        }
        return left+1; // coz mann lo 3 elementsunie mile toh 0,1,2 so for 0 based indexing  we used 3
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)