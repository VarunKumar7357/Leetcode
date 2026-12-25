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
    public TreeNode bstFromPreorder(int[] preorder) {
       TreeNode root= new TreeNode(preorder[0]);
        for(int i=1;i<preorder.length;i++){
            TreeNode node= new TreeNode(preorder[i]);
            TreeNode cur=root;
            while(true){
                if(node.val<cur.val){
                     if(cur.left==null){
                        cur.left=node;
                        break;
                     }
                     else{
                        cur=cur.left;
                     }
                }
               else if(node.val>cur.val){
                   if(cur.right==null){
                      cur.right=node;
                      break;
                   }
                   else{
                    cur=cur.right;
                   }
               }
            }
        }
        return root;
        
    }
}