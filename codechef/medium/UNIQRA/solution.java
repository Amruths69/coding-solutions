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