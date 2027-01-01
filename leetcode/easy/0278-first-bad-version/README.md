# First Bad Version

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2,..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

 

Original
Java
 **Example 1:** 

```
Input: n = 5, bad = 4
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.

```

 **Example 2:** 

```
Input: n = 1, bad = 1
Output: 1

```

 

 **Constraints:** 

- `1 <= bad <= n <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 64.54%)  
**Memory:** 41.4 MB (beats 70.11%)  
**Submitted:** 2027-01-01T23:21:45.395Z  

```java
/* The isBadVersion API is defined in the parent class VersionControl.
   It returns true if the given version is bad, otherwise false. */

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1; 
        // Search range ka starting point.
        // First version se searching start hogi.

        int right = n;
        // Search range ka ending point.
        // Last version tak searching kar sakte hain.

        while (left < right) {
            // Jab tak left aur right alag hain,
            // tab tak binary search continue rahegi.

            int mid = left + (right - left) / 2;
            // Left aur right ke beech ka middle version calculate kar rahe hain.
            // Overflow avoid karne ke liye ye formula use kiya hai.

            if (isBadVersion(mid)) {
                // Check kar rahe hain ki mid version bad hai ya nahi.
                // Agar true aaya, toh mid bad version hai.

                right = mid;
                // Mid khud bhi first bad version ho sakta hai.
                // Isliye right ko mid par shift karenge.
                // Search ab left se mid tak hogi.

            }
            else {
                // Agar mid bad nahi hai, toh mid ek good version hai.

                left = mid + 1;
                // Mid ko answer nahi maan sakte.
                // Isliye uske next version se searching start karenge.
                // Search range ab mid+1 se right tak hogi.
            }
        }

        return left;
        // Jab left == right ho jayega, loop terminate hoga.
        // Left hi first bad version hoga.
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-bad-version/)