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
    public boolean isSymmetric(TreeNode root) {
        if(root==null){
            return false;
        }
        List<Integer> list1= new ArrayList<>();
        List<Integer> list2= new ArrayList<>();
        dfs(root.left,list1, true);
        dfs(root.right, list2, false);
        
        return list1.equals(list2);
    }

    public void dfs(TreeNode root, List<Integer> list, boolean bool){
        Queue<TreeNode> q= new LinkedList<>();
        q.offer(root);
        
        while(!q.isEmpty()){
                TreeNode cur= q.poll();
                if (cur == null) {
                list.add(null);
                continue;
            }
            list.add(cur.val);
               if(bool){
                 q.offer(cur.left);
                 q.offer(cur.right);
               }
               else{
                 q.offer(cur.right);
                 q.offer(cur.left);
               }
        }
    }
}