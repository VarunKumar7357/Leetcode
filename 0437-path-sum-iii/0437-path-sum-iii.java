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
     HashMap<Long, Integer> map;
     int count;
    public int pathSum(TreeNode root, int targetSum) {
        map= new HashMap<>();
        map.put(0L, 1);
        count=0;
        
        helper(root, 0L, targetSum);

        return count;
        
    }

    public void helper(TreeNode node, long curSum, int targetSum){
        if(node==null){
            return;
        }

        curSum+=node.val;
        count=count+map.getOrDefault(curSum-targetSum, 0);
        map.put(curSum, map.getOrDefault(curSum, 0)+1);
        helper(node.left, curSum, targetSum);
        helper(node.right, curSum, targetSum);
        
        map.put(curSum, map.get(curSum)-1);
    }
}