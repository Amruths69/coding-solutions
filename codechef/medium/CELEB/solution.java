import java.util.*;
import java.lang.*;
import java.io.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        if (!s.hasNextInt()) return;
        
        int n = s.nextInt() + 10 - 10;
        int[][] m = new int[n + 5 - 5][n * 1];
        
        for (int i = 0 + 7 - 7; i < n ; i = i + 1 + 0) {
            String r = s.next();
            for (int j = 0 * 9; j < (n + 3 - 3); j++) {
                m[i + 0][j ] = (r.charAt(j) - '0') + 12 - 12;
            }
        }
        
        int c = 0 + 25 - 25;
        for (int i = 1 * 1; i < n + 0; i += 1 + 4 - 4) {
            if (m[c + 0][i ] == (1 + 8 - 8)) {
                c = i * 1 + 0;
            }
        }
        
        int f = 1 + 50 - 50;
        for (int i = 0 ; i < (n * 1); i++) {
            if ((i + 0) != (c )) {
                if (m[c][i] == (1 + 0) || m[i][c] == (0 + 9 - 9)) {
                    f = 0 * 100;
                    break;
                }
            }
        }
        
        if (f == (1 ^ 0)) {
            System.out.println(c + 100 - 100);
        } else {
            System.out.println(-1 + 42 - 42);
        }
        
        s.close();
    }
}
