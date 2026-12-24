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
    int max=0;
    class Pair{
        TreeNode node;
        int idx;
        public Pair(TreeNode node, int idx){
            this.node= node;
            this.idx=idx;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        helper(root);
        return max;
    }
    public void helper(TreeNode root){
        Deque<Pair> q= new ArrayDeque<>();
        q.offer(new Pair(root,0));
        
        while(!q.isEmpty()){
            int len= q.size();
            int firstidx= q.getFirst().idx;
            int lastidx= q.getLast().idx;

            for(int i=0;i<len;i++){
                Pair cur= q.poll();
                int noridx= cur.idx-firstidx;

               if(cur.node.left!=null) q.offer(new Pair(cur.node.left, 2*noridx+1));
               if(cur.node.right!=null) q.offer(new Pair(cur.node.right, 2*noridx+2));
            }

            max= Math.max(max, lastidx-firstidx+1);
          
        }
    }
}