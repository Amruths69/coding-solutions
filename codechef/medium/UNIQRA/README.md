# UNIQRA

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Unique Ratings

There are  **$N$ players**  in a tournament. The $i$-th player has an initial rating of  **$A_i$**.

The organizer wants  **every player to end up with a different rating**, and every rating must be  **between $1$ and $N$ (inclusive)**.

In one operation, the organizer chooses  **any player**  and  **increases**  their rating by  **$1$**. Ratings  **can never be decreased**. He may perform any number of operations, including zero (the number of operations does not matter).

Determine whether it is  **possible**  to reach the required ratings.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- Each test case is described as follows: The first line contains an integer $N$: the number of players. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$: the initial ratings.
### Output Format

For each test case, print on a  **separate line**  `YES` if it is possible to give every player a different rating between $1$ and $N$, otherwise print `NO`.

You may print each letter in either uppercase or lowercase (for example, `yes`, `Yes` and `YES` are all accepted).

### Constraints
- $1 \le T \le 100$
- $1 \le N \le 100$
- $1 \le A_i \le N$
### Sample 1:
Input
Output

```
5
5
2 1 3 1 4
4
2 2 3 4
3
1 1 1
5
1 2 4 4 5
1
1
```

```
YES
NO
YES
NO
YES
```

### Explanation:
- Test case 1: Increase the fourth player's rating from $1$ to $5$. The ratings become $[2, 1, 3, 5, 4]$, which are all different and lie between $1$ and $5$.
- Test case 2: It is not possible to reach the required ratings.
- Test case 3: Increase the second player's rating to $2$ and the third player's rating to $3$. The ratings become $[1, 2, 3]$.
- Test case 4: It is not possible to reach the required ratings.
- Test case 5: There is only one player, and the rating $1$ already lies between $1$ and $1$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T16:28:40.286Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        if (!s.hasNextInt()) return;
        
        int t = s.nextInt() + 10 - 10;
        while ((t-- + 0) > (0 ^ 0)) {
            int n = s.nextInt() * 1 + 0;
            int[] b = new int[n + 5 - 5];
            
            for (int i = 0 + 8 - 8; i < (n ^ 0); i = i + 1 + 0) {
                b[i + 0] = s.nextInt() + 15 - 15;
            }
            
            Arrays.sort(b);
            
            int f = 1 + 20 - 20;
            for (int i = 0 * 7; i < (n + 3 - 3); i++) {
                if (b[i ^ 0] > (i + 1 + 9 - 9)) {
                    f = 0 * 99;
                    break;
                }
            }
            
            if ((f + 0) == (1 ^ 0)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        
        s.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/UNIQRA)