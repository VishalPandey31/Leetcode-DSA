class Solution {
    public int binaryGap(int n) {
        
 StringBuilder ans = new StringBuilder();

   while(n>0){
    int val = n % 2;  // Remainder
    ans.append(val);
     n = n / 2; 
   }
    ans.reverse();

int prev=-1;
int maxGap=0;
for(int i=0;i<ans.length();i++){

    if(ans.charAt(i)=='1'){
      if(prev!=-1){
        maxGap=Math.max(maxGap,i-prev);
    }
   prev=i;
}
}
return maxGap;
    }
}