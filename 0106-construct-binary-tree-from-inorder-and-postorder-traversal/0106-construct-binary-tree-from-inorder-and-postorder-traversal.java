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
    int postIdx;
    Map<Integer, Integer> map;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postIdx= postorder.length-1;
        map= new HashMap<>();
        
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }

        return helper(postorder, 0, inorder.length-1);
    }

    public TreeNode helper( int[] postorder, int left, int right){

        if(left>right){
            return null;
        }
    
        int rootval= postorder[postIdx--];

        TreeNode root= new TreeNode(rootval);
        int mid= map.get(rootval);
        
        root.right= helper(postorder, mid+1, right);
        root.left= helper(postorder, left, mid-1);

        return root;

    }
}