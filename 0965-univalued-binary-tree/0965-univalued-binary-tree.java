class Solution {
    public boolean isUnivalTree(TreeNode root) {

        ArrayList<Integer> list = new ArrayList<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){

            TreeNode curr = q.poll();

            list.add(curr.val);

            if(curr.left != null){
                q.add(curr.left);
            }

            if(curr.right != null){
                q.add(curr.right);
            }
        }

        for(int i = 1; i < list.size(); i++){

            if(!list.get(i).equals(list.get(0))){
                return false;
            }
        }

        return true;
    }
}