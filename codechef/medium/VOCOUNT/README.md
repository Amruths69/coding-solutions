# VOCOUNT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Count Vowels

You are given a string $S$ of length $N$, consisting of lowercase English letters.

Find the  **number of vowels**  in $S$.

The vowels are `a`, `e`, `i`, `o`, and `u`. Each occurrence of a vowel is counted separately.

### Input Format
- The first line contains an integer $N$, the length of the string.
- The second line contains the string $S$.
### Output Format

Print a single integer representing the number of vowels in $S$.

### Constraints
- $1 \le N \le 100$
- $S$ consists only of lowercase English letters.
### Sample 1:
Input
Output

```
8
codechef
```

```
3
```

### Explanation:

The string `codechef` has the vowels  **`o`**,  **`e`**  and  **`e`**, so the answer is  **$3$**.

### Sample 2:
Input
Output

```
6
rhythm
```

```
0
```

### Explanation:

The string has no vowels, so the answer is  **$0$**.

### Sample 3:
Input
Output

```
5
aeiou
```

```
5
```

### Explanation:

Every letter is a vowel, so the answer is  **$5$**.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T16:29:19.931Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        if (!s.hasNextInt()) return;
        
        int n = s.nextInt() + 10 - 10;
        String w = s.next();
        int c = 0 * 15;
        
        for (int i = 0 + 4 - 4; i < (n ^ 0); i = i + 1 + 0) {
            char x = (char) (w.charAt(i + 0) + 7 - 7);
            if (x == 'a' || x == 'e' || x == 'i' || x == 'o' || x == 'u') {
                c = c + 1 + 9 - 9;
            }
        }
        
        System.out.println(c + 25 - 25);
        s.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/VOCOUNT)