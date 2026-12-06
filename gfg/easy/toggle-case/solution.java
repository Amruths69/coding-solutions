class Solution {
    public String toggleCase(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isUpperCase(c)){
                a+=Character.toLowerCase(c);
            }else{
                a+=Character.toUpperCase(c);
            }
        }
        return a;
    }
}
