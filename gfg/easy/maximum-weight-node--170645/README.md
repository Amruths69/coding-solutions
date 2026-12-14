# Maximum Weight Node

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array exits[] of size n, where each index represents a node and exits[i] represents the node that node i points to. If exits[i] = -1, node i does not point to any node.

The weight of a node i is the sum of the indices of all nodes that point to node i.

Find the node with the maximum weight. If multiple nodes have the same maximum weight, return the node with the largest index.

 **Note:**  Nodes are indexed from 0 to n - 1. A node has a weight of 0 if no other node points to it.

  Examples:  

```
Input: exits[] = [2, 0, -1, 2]
Output: 2
Explanation: Nodes 1 and 3 point as follows: 1 → 0 → 2 ← 3. 
The weights are weight[0] = 1, weight[1] = 0, weight[2] = 0 + 3 = 3, and weight[3] = 0. Thus, node 2 has the maximum weight.
```

```
Input: exits[] = [-1]
Output: 0
Explanation: No node points to node 0, so its weight is 0. Since it is the only node, the answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T08:08:36.609Z  

```java
class Solution {
    public int maxWeightNode(int[] exits) {
        // code here
        int[] ans=new int[exits.length];
        for(int i=0;i<exits.length;i++){
            if(exits[i]!=-1){
                ans[exits[i]]+=i;
                
            }
        }
        int m=-1;
        int a=-1;
        for(int i=0;i<exits.length;i++){
            if(m<=ans[i]){
                m=ans[i];
                a=i;
            }
            else continue;
        }
        return a;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-weight-node--170645/1)