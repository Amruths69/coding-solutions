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