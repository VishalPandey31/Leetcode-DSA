class Solution {
    public int balancedStringSplit(String s) {
        
         int val=0;
       int ans=0;

       for(int i=0;i<s.length();i++){
         
        if(s.charAt(i)=='R'){
            val++;
       }else{
        val--;
       }

       if(val==0){
        ans++;
       }

    }
    return ans;
    }
}