class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        TreeSet<Integer>a=new TreeSet<>();
        TreeSet<Integer>b=new TreeSet<>();
        
        int n=Math.min(nums1.length,nums2.length);
        int[] ans=new int[n];
        for(int i=0;i<nums1.length;i++){
            a.add(nums1[i]);
            
        }
        for(int i=0;i<nums2.length;i++){
            
            b.add(nums2[i]);
        }
        int c=0;
        for(int i:a){
            if(b.contains(i)){
                ans[c]=i;
                c++;
            }
        }
        int[] ad=new int[c];
        
        for(int i=0;i<c;i++){
            ad[i]=ans[i];
          
        }
        return ad;

        
    }
}