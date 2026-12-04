class Solution {
    int factorial(int n) {
        // code here
        int j=1;
        if(n<1)return j;
        j=n*factorial(n-1);
        return j;
        
        
    }
}
