# Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a `triangle` array, return  *the minimum path sum from top to bottom*.

For each step, you may move to an adjacent number of the row below. More formally, if you are on index `i` on the current row, you may move to either index `i` or index `i + 1` on the next row.

 

Original
Java
 **Example 1:** 

```
Input: triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
Output: 11
Explanation: The triangle looks like:
   2
  3 4
 6 5 7
4 1 8 3
The minimum path sum from top to bottom is 2 + 3 + 5 + 1 = 11 (underlined above).

```

 **Example 2:** 

```
Input: triangle = [[-10]]
Output: -10

```

 

 **Constraints:** 

- 1 <= triangle.length <= 200
- triangle[0].length == 1
- triangle[i].length == triangle[i - 1].length + 1
- -104 <= triangle[i][j] <= 104

 

 **Follow up:**  Could you do this using only `O(n)` extra space, where `n` is the total number of rows in the triangle?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 79.16%)  
**Memory:** 44.6 MB (beats 95.36%)  
**Submitted:** 2026-12-08T16:31:30.413Z  

```java

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size();

        int[] dp = new int[n];

        // Copy the last row into DP
        for (int j = 0; j < n; j++) {
            dp[j] = triangle.get(n - 1).get(j);
        }

        // Move from bottom to top
        for (int i = n - 2; i >= 0; i--) {

            for (int j = 0; j <= i; j++) {

                dp[j] = triangle.get(i).get(j)
                      + Math.min(dp[j], dp[j + 1]);
            }
        }

        return dp[0];
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/triangle/)