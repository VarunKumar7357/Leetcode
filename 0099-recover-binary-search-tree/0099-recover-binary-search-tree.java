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
    public void recoverTree(TreeNode root) {
        Deque<TreeNode> stack= new ArrayDeque<>();
        TreeNode prev= null;
        TreeNode cur=root;
        TreeNode first=null;
        TreeNode second= null;


        while(!stack.isEmpty() || cur!=null){
        
                while(cur!=null){
                    stack.push(cur);
                    cur=cur.left;
                }

                cur=stack.pop();

                if(prev !=null && prev.val>cur.val){
                    if(first==null){
                        first=prev;
                    }
                    second=cur;
                }
                prev=cur;

                cur=cur.right;
        }
        int temp=first.val;
        first.val=second.val;
        second.val=temp;
    }
    
}