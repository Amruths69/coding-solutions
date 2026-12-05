# LCPPAS20 - Rating 550

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Print Squares

Write a program to output the squares (using multiplication) of numbers from 1 to 5 on separate lines.

### Sample 1:
Input
Output

```

```

```
1 - 1  
2 - 4  
3 - 9  
4 - 16  
5 - 25  
```

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T03:33:17.101Z  

```c_cpp
#include <iostream>
using namespace std;

int main() {
    for (int i = 1; i <= 5; i++) {
        cout << i << " - " << i * i << endl;
    }

    return 0;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LCPPAS20)