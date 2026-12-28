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
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        
        if(root==null){
            return null;
        }
        
       int left= helper(root.left);
       int right= helper(root.right);

       if(left==right){
          return root; 
       }
       else if(left>right){
          return subtreeWithAllDeepest( root.left);
       }
       else{
          return subtreeWithAllDeepest( root.right);
       }
    }

    public int helper(TreeNode root){
            if(root==null){
                return 0;
            }

            int left= 1+helper(root.left);
            int right= 1+helper(root.right);

            return Math.max(left, right);
    }
}