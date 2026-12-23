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
    public int sumNumbers(TreeNode root) {
        if(root==null){
            return 0;
        }
        List<Integer> res= new ArrayList<>();
        helper(root, res,0);
        int sum=0;
        for(int i: res){
            sum+=i;
        }
        return sum;
    }

    public void helper(TreeNode root, List<Integer> list, int cursum){
        if(root==null){
            return ;
        }
         cursum=(cursum*10)+root.val; 
        if(root.left==null && root.right==null){
               list.add(cursum);
        }
        else{
            helper(root.left, list, cursum);
            helper(root.right, list, cursum);
        }
    }
}