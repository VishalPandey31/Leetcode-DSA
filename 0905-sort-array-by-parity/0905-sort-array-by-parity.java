class Solution {
    public int[] sortArrayByParity(int[] nums) {
        
        ArrayList <Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
          if(nums[i]%2==0){
             ans.add(nums[i]);
          }
         
    }
     for(int j=0;j<nums.length;j++){
        if(nums[j]%2==1){
             ans.add(nums[j]);
          }
       }
      
      int result[] = new int[ans.size()];

      for(int k=0;k<ans.size();k++){
         result[k]=ans.get(k);
      }
      return result;
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna