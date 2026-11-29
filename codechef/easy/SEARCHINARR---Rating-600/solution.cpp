public static String solve(int N, int X, int[] A) {
    int f=0;
        for(int i:A){
            if(X==A[i]){
                f++;
                break;
            }else{
                continue;
                
            }
            
        }
        return f==1?"Yes":"No";
}