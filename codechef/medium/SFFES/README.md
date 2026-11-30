# SFFES

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Street Food Festival

A city is preparing a food festival on a long, straight street. The street starts at the entrance gate, at position $0$, and extends in one direction.

There are $N$ food stalls, and the $i$-th stall is initially at position $x_i$, which is its distance in meters from the gate. Several stalls may be marked at the same position, since this is only an early plan.

To leave enough room for visitors, every two stalls must be at least $T$ meters apart. Each stall may be shifted toward or away from the gate to a new position $x'_i$. Stalls may change their order, and new positions do not have to be integers. However, no stall can be placed beyond the gate, so its position cannot be negative.

The spacing rule applies only to the final positions. Treat each stall as a single point.

The organizers want to limit the largest shift made by any stall. Find the  **minimum value of $D$**  such that all of the following conditions can be satisfied:

- $|x_i - x'_i| \le D$ for every stall $i$.
- $|x'_i - x'_j| \ge T$ for every two different stalls $i$ and $j$.
- $x'_i \ge 0$ for every stall $i$.
### Input Format
- The first line contains an integer $K$, the number of test cases.
- The first line of each test case contains an integer $N$ and a real number $T$, the number of stalls and the minimum required distance between them.
- Each of the next $N$ lines contains a real number $x_i$, the initial position of the $i$-th stall.
### Output Format

For each test case, print the minimum value of $D$ on a separate line, with exactly $4$ digits after the decimal point.

### Constraints
- $1 \le K \le 30$
- $1 \le N \le 10000$
- $0 \le T \le 10^6$
- $0 \le x_i \le 10^6$
- $x_1 \le x_2 \le \cdots \le x_N$
- $T$ and every $x_i$ have at most $3$ digits after the decimal point.
### Sample 1:
Input
Output

```
3
2 6
3
5
3 4
10
11
12
4 2
0
0.2
0.3
7
```

```
2.0000
3.0000
3.7000
```

### Explanation:

 **Test case 1:**  Shift the stalls from positions $3$ and $5$ to positions $1$ and $7$. Each stall moves $2$ meters.

A smaller value is not possible. The distance between the stalls must increase from $2$ to at least $6$ meters. If both moved less than $2$ meters, the distance could not increase by $4$ meters.

 **Test case 2:**  Shift the stalls from positions $10$, $11$ and $12$ to positions $7$, $11$ and $15$. They move $3$, $0$ and $3$ meters.

A smaller value is not possible. With three stalls spaced at least $4$ meters apart, the two outermost final positions must be at least $8$ meters apart. The stalls placed there started at most $2$ meters apart. Their distance must increase by at least $6$ meters, so one of them must move at least $3$ meters.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:42:11.660Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SFFES)