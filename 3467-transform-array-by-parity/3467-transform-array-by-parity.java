class Solution {
    public int[] transformArray(int[] nums) {
        
        ArrayList <Integer> val=new ArrayList<>();
        for(int i =0;i<nums.length;i++){
       
                val.add(nums[i] % 2);
            
        }
       Collections.sort(val);
      

      int ans[]=new int[val.size()];

      for(int i=0;i<val.size();i++){
          ans[i]=val.get(i);
      }
        
        return ans;
    }
    }


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna