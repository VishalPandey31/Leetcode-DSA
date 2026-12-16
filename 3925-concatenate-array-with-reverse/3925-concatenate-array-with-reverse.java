class Solution {
    public int[] concatWithReverse(int[] nums) {

      int n=nums.length;
      int val[]=new int[n*2];

      for(int i=0;i<nums.length;i++){
          val[i]=nums[i];
            
                  }
      for(int i=n-1;i>=0;i--){
         val[2*n-1-i]=nums[i];
      }
      return val;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna