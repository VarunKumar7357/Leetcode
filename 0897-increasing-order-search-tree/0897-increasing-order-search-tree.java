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
    public TreeNode increasingBST(TreeNode root) {
        if(root==null){
            return new TreeNode();
        }

        Queue<TreeNode> q= new LinkedList();
        helper(root, q);
        
        TreeNode node= q.peek();
        while(!q.isEmpty()){
            TreeNode cur= q.poll();
            cur.left=null;
            cur.right=q.peek();
        }

        return node;
    }

    public void helper(TreeNode root, Queue<TreeNode> q){
        if(root==null){
            return;
        }
        helper(root.left, q);
        q.offer(root);
        helper(root.right, q);
    }
}