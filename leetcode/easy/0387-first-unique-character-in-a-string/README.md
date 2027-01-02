# First Unique Character in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, find the **first** non-repeating character in it and return its index. If it **does not** exist, return `-1`.

 

Original
Java
 **Example 1:** 

 **Input:** s = "leetcode"

 **Output:** 0

 **Explanation:** 

The character `'l'` at index 0 is the first character that does not occur at any other index.

 **Example 2:** 

 **Input:** s = "loveleetcode"

 **Output:** 2

 **Example 3:** 

 **Input:** s = "aabb"

 **Output:** -1

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 39 ms (beats 8.73%)  
**Memory:** 46.9 MB (beats 8.55%)  
**Submitted:** 2027-01-02T00:01:18.898Z  

```java
import java.util.*;

class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> f = new HashMap<>();

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (f.containsKey(ch)) {
                f.put(ch, f.get(ch) + 1);
            } 
            else {
                f.put(ch, 1);
            }
        }

        // Step 2: Find first unique character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (f.get(ch) == 1) {
                return i;
            }
        }

        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-unique-character-in-a-string/)