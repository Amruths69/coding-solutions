# Combinations

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers `n` and `k`, return  *all possible combinations of*  `k`  *numbers chosen from the range*  `[1, n]`.

You may return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: n = 4, k = 2
Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
Explanation: There are 4 choose 2 = 6 total combinations.
Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.

```

 **Example 2:** 

```
Input: n = 1, k = 1
Output: [[1]]
Explanation: There is 1 choose 1 = 1 total combination.

```

 

 **Constraints:** 

- 1 <= n <= 20
- 1 <= k <= n

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 59.06%)  
**Memory:** 97.7 MB (beats 46.37%)  
**Submitted:** 2026-12-02T00:40:35.401Z  

```java
//daily-dump
class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    void solve(int start, int n, int k, List<Integer> temp) {

        // Base case: combination contains k elements
        if (temp.size() == k) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i <= n; i++) {

            // Choose
            temp.add(i);

            // Explore next numbers
            solve(i + 1, n, k, temp);

            // Undo the choice (backtracking)
            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {

        solve(1, n, k, new ArrayList<>());

        return ans;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/combinations/)