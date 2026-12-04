class Solution {
    public boolean isUnivalTree(TreeNode root) {

          if(root == null){
            return true;
        }
      return solve(root,root.val);
      
    }
    public boolean solve(TreeNode root,int value){
      if(root==null){
    return true;
      }

      if(root.val!=value){
        return false;
      }

      return solve(root.left, value) && solve (root.right,value);
    }
}