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
    Map<Integer, Integer> map;
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        map= new HashMap<>();

        for(int i=0;i<postorder.length;i++){
            map.put(postorder[i], i);
        }

        return helper(preorder, 0, preorder.length-1, 0, postorder.length-1);
    }

    public TreeNode helper(int[] preorder, int prestart, int preend, int poststart, int postend){
        if(prestart>preend){
            return null;
        }

        TreeNode root= new TreeNode(preorder[prestart]);

        if(prestart== preend){
            return root;
        }

        int leftrootval= preorder[prestart+1];
        int postIdx= map.get(leftrootval);
        int leftsize= postIdx-poststart+1;

        root.left= helper(preorder, prestart+1, prestart+leftsize, poststart, postIdx);
        root.right= helper(preorder, prestart+leftsize+1, preend, postIdx+1, postend-1);

        return root;
    }
}