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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list= new ArrayList<>();
        if (root == null) return list;
        Deque<TreeNode> q= new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int level= q.size();
            double sum=0;

            for(int i=0;i<level;i++){
                TreeNode cur= q.poll();
                sum+=cur.val;

                if(cur.left !=null ) q.offer(cur.left);
                if(cur.right != null) q.offer(cur.right);
            }

            list.add(sum/level);
        }

        return list;
    }
}