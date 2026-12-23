/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<Integer> res= new ArrayList<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        dfs(root, target, k);
        return res;
    }
    public int dfs(TreeNode node , TreeNode target, int k){
        if(node==null){
            return -1;
        }

        if(node ==target){
            collectBelow(node , k);
            return 1;
        }
        int left= dfs(node.left, target, k);
        if(left!=-1){
            if(left==k) res.add(node.val);
            else if(left<k) collectBelow(node.right, k-left-1);
            return left+1;
        }

        int right= dfs(node.right, target, k);
        if(right!=-1){
            if(right==k) res.add(node.val);
            else if(right<k) collectBelow(node.left, k-right-1);
            return right+1;
        }
       return -1;
    }

    public void collectBelow(TreeNode root, int k){
        if(root==null || k<0) return;

        if(k==0){
            res.add(root.val);
            return;
        }
        collectBelow(root.left, k-1);
        collectBelow(root.right, k-1);
    }
}