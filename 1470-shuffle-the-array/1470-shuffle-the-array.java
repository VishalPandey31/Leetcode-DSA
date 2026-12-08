class Solution {
    public int[] shuffle(int[] nums, int n) {
        

ArrayList <Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
              ans.add(nums[i]);
              ans.add(nums[i + n]);
        }
        int res[]=new int [n*2];

        for(int j=0;j<2*n;j++){
               res[j]=ans.get(j);
              }

              return res;
    }
}