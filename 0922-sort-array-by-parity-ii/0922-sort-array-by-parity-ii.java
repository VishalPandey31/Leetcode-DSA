class Solution {
    public int[] sortArrayByParityII(int[] nums) {
ArrayList<Integer> even = new ArrayList<>();
ArrayList<Integer> odd = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
          if(nums[i]%2==0){
            even.add(nums[i]);
          }else {
            odd.add(nums[i]);
          }

        }
        int o=0;
        int e=0;
        int ans[]=new int[nums.length];
        for(int j=0;j<nums.length;j++){
           
           if(j%2==0){
            ans[j]=even.get(e);
            e++;
           }else{
            ans[j]=odd.get(o);
            o++;
           }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna