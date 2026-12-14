class Solution {
    public int maxWeightNode(int[] exits) {
        // code here
        int[] ans=new int[exits.length];
        for(int i=0;i<exits.length;i++){
            if(exits[i]!=-1){
                ans[exits[i]]+=i;
                
            }
        }
        int m=-1;
        int a=-1;
        for(int i=0;i<exits.length;i++){
            if(m<=ans[i]){
                m=ans[i];
                a=i;
            }
            else continue;
        }
        return a;
    }
}