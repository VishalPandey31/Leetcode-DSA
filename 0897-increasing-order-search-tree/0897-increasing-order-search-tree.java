
class Solution {

    TreeNode dummy=new TreeNode(-1);
    TreeNode curr=dummy;

    public TreeNode increasingBST(TreeNode root) {
        
       solve(root);
       return dummy.right;
    }

    public void solve(TreeNode root){

     if(root==null){
       return ;
     }

solve(root.left);

curr.right=root;
root.left=null;
curr=root;

solve(root.right);


        

    }
}