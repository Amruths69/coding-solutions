import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int g=Integer.MIN_VALUE;
            int h=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                if(a[i]>g){
                    h=g;
                    g=a[i];
                }else if(a[i]<g && a[i]>h){
                    h=a[i];
                }
            }
            System.out.println(h+g);
            // Your code goes here
            
        }
    }
}
