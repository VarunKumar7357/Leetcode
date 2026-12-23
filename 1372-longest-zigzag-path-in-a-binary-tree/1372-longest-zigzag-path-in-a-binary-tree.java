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
    int maxlen=0;
    public int longestZigZag(TreeNode root) {
        if(root==null){
            return 0;
        }
        
        helper(root.left,1, false);
        helper(root.right,1, true);
        return maxlen;
    }

    public void helper(TreeNode root, int c, boolean bool){
        if(root==null){
            return;
        }

        maxlen= Math.max(maxlen, c);

        if(bool){
            helper(root.left, c+1, false);
            helper(root.right, 1, true);
        }  
        else{
            helper(root.right, c+1, true);
            helper(root.left, 1, false);
        } 
    }
}