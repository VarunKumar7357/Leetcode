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
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> res= new ArrayList<>();
        HashMap<String, Integer> map= new HashMap<>();

        helper(root, res, map);

        return res;
    }
    public String helper(TreeNode root, List<TreeNode> res, HashMap<String, Integer> map){

        if(root==null){
            return "#";
        }

        String left= helper(root.left, res, map);
        String right= helper(root.right, res, map);

        String tomap= root.val + ", "+ left + "," + right;

        int count= map.getOrDefault(tomap, 0)+1;

        map.put(tomap, count);

        if(count==2){
            res.add(root);
        }

        return tomap;
    } 
}