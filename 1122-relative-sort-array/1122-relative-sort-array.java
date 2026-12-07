class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        
        Arrays.sort(arr1);

        int ans[]=new int[arr1.length];
        boolean [] used=new boolean[arr1.length];

         int k=0;
        for(int i=0;i<arr2.length;i++){
            
            for(int j=0;j<arr1.length;j++){

             if(arr1[j]==arr2[i] && !used[j]){
                ans[k]=arr1[j];
               k++;
               used[j]=true;
             }   
        }
    }

    for(int j=0;j<arr1.length;j++){
        if(!used[j]){
            ans[k]=arr1[j];
            k++;
        }
    }
    return ans;
}
}