# Minimum Lights to Illuminate a Road

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `lights` of length `n`, representing positions 0 through `n - 1` on a road.

For each position `i`:

- If `lights[i] = v`, where `v > 0`, there is a working bulb at position `i` that **illuminates** every position from `max(0, i - v)` to `min(n - 1, i + v)`, inclusive.
- If `lights[i] = 0`, there is no working bulb at position `i`.

A position is **visible** if it is illuminated by **at least** one working bulb.

You may install **additional** bulbs at **any** positions. Each additional bulb installed at position `j` **illuminates** positions from `max(0, j - 1)` to `min(n - 1, j + 1)`, inclusive.

Return the minimum number of additional bulbs required to make **every** position on the road visible.

 

Original
Java
 **Example 1:** 

 **Input:** lights = [0,0,0,0]

 **Output:** 2

 **Explanation:** 

One optimal placement is:

- Install an additional bulb at position 1, illuminating positions `[0, 1, 2]`.
- Install an additional bulb at position 3, illuminating positions `[2, 3]`.

Therefore, the minimum number of additional bulbs required is 2.

 **Example 2:** 

 **Input:** lights = [0,0,0,2,0]

 **Output:** 1

 **Explanation:** 

- Since `lights[3] = 2`, the working bulb at position 3 illuminates positions `[1, 2, 3, 4]`.
- Installing an additional bulb at position 1 illuminates positions `[0, 1, 2]`, making every position visible.
- Therefore, the minimum number of additional bulbs required is 1.

 

 **Constraints:** 

- `1 <= n == lights.length <= 105`
- `0 <= lights[i] <= n`

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 84.00%)  
**Memory:** 193.3 MB (beats 46.00%)  
**Submitted:** 2026-12-28T18:08:56.460Z  

```java

class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        // Step 1: Create difference array
        int[] diff = new int[n + 1];

        // Step 2: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);

                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                diff[right + 1]--;
            }
        }

        // Step 3: Calculate prefix sum
        int coverage = 0;

        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            // Position is not illuminated
            if (coverage == 0) {
                count++;
            }

            // Position is illuminated
            else {

                ans += (count + 2) / 3;

                count = 0;
            }
        }

        // Step 4: Handle remaining dark positions
        ans += (count + 2) / 3;

        return ans;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)