class Solution {
    public int[] constructTransformedArray(int[] nums) {
        
                   int n=nums.length;
                   int val[]=new int[n];
        for(int i=0;i<n;i++){
           if(nums[i]==0){
            val[i]=0;
           }else{

            int newIndex=((i+nums[i])%n+n)%n;
            val[i]=nums[newIndex];
           }
        }
        return val;
    }
}