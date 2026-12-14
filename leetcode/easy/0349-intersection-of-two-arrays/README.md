# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return  *an array of their intersection*. Each element in the result must be  **unique**  and you may return the result in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 1000
- 0 <= nums1[i], nums2[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 28.29%)  
**Memory:** 44.9 MB (beats 7.03%)  
**Submitted:** 2026-12-14T16:48:06.642Z  

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        TreeSet<Integer>a=new TreeSet<>();
        TreeSet<Integer>b=new TreeSet<>();
        
        int n=Math.min(nums1.length,nums2.length);
        int[] ans=new int[n];
        for(int i=0;i<nums1.length;i++){
            a.add(nums1[i]);
            
        }
        for(int i=0;i<nums2.length;i++){
            
            b.add(nums2[i]);
        }
        int c=0;
        for(int i:a){
            if(b.contains(i)){
                ans[c]=i;
                c++;
            }
        }
        int[] ad=new int[c];
        
        for(int i=0;i<c;i++){
            ad[i]=ans[i];
          
        }
        return ad;

        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)