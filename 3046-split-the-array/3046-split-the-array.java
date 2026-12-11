class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        ArrayList<Integer> nums1=new ArrayList<>();
         ArrayList<Integer> nums2=new ArrayList<>();

        for(int i=0;i<nums.length;i++){
       

       if(!nums1.contains(nums[i])){
            nums1.add(nums[i]);
       }else if(!nums2.contains(nums[i])){
          nums2.add(nums[i]);
       }else {
        return false;
       }
        }
        return true;
     
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna