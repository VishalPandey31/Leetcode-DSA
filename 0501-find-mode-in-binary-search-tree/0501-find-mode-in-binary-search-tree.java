/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
      List<Integer> list=new ArrayList<>();  //2


    public int[] findMode(TreeNode root) {  //3
 List<Integer> ans=new ArrayList<>();//5
        inorder(root);//4
     
  
     int max=0;

     for(int i=0;i<list.size();i++){//6

         int count=0;
         for(int j=0;j<list.size();j++){
           
           if(list.get(i).equals(list.get(j))){
            count++;
           }
         }

         if(count>max){//7
            max=count;
            ans.clear();
            ans.add(list.get(i));

         }else if(count==max && !ans.contains(list.get(i))){
            ans.add(list.get(i));
         }
     }

     int res[]=new int[ans.size()];//8

     for(int i=0;i<ans.size();i++){
     res[i]=ans.get(i);
     }
     return res;

    }
  public void inorder(TreeNode root){      //1

          if(root==null){
            return ;
           }

           inorder(root.left);
           list.add(root.val);
           inorder(root.right);
           
           
             }
      

    
}