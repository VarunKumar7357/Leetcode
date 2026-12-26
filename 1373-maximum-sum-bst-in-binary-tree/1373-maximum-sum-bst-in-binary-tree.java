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
   private int maxsum=0;

    private class Info{
        boolean isbalanced;
        int sum;
        int max;
        int min;

        public Info(boolean isbalanced, int sum, int max, int min){
            this.isbalanced= isbalanced;
            this.sum=sum;
            this.max=max;
            this.min=min;
        }

    }
    public int maxSumBST(TreeNode root) {
        dfs(root);
        return maxsum;
    }

    public Info dfs(TreeNode root){
          if(root==null){
            return new Info(true, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
          }

          Info left= dfs(root.left);
          Info right= dfs(root.right);

          if(left.isbalanced && right.isbalanced && left.max<root.val && root.val<right.min){
              int sum= left.sum + root.val+ right.sum;
              maxsum= Math.max(maxsum, sum);
              int max= Math.max(root.val, right.max);
              int min= Math.min(root.val, left.min);
              return new Info(true, sum, max, min);
          }

          return new Info(false, 0,0,0);
    }
    
}