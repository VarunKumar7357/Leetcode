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
    List<TreeNode> res;
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        res= new ArrayList<>();

        HashSet<Integer> set= new HashSet<>();
        for(int i=0;i<to_delete.length;i++){
            set.add(to_delete[i]);
        }

        root= helper(root, set);
        if(root !=null){
            res.add(root);
        }
        return res;
    }

    public TreeNode helper(TreeNode root, HashSet<Integer> set){
          if(root==null){
            return null;
          }

         root.left= helper(root.left, set);
         root.right= helper(root.right, set);

          if(set.contains(root.val)){
            if(root.left != null){
               res.add(root.left);
            }
            if(root.right != null){
               res.add(root.right);
            }

            return null;
          }

          return root;
    }
}