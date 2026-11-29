class Solution {
    public void printFloydTriangle(int n) {
        // code here
        int t=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(t+" ");
                t++;
            }
            System.out.println();
        }
    }
}