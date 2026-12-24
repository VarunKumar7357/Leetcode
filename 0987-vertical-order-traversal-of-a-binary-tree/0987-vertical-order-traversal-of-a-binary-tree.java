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
    TreeMap<Integer, List<Integer>> map;
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        map= new TreeMap<>();
        if(root==null){
            return new ArrayList<>();
        }
        helper(root);

        return new ArrayList<>(map.values());
    }
    class Pair{
        TreeNode node;
        int idx;

        public Pair(TreeNode node, int idx){
            this.node= node;
            this.idx= idx;
        }
    }

    public void helper(TreeNode root){
        Queue<Pair> q= new ArrayDeque<>();
        q.offer(new Pair(root, 0));

        while(!q.isEmpty()){
             int len= q.size();
             Map<Integer, List<Integer>> levelMap= new HashMap<>();

             for(int i=0;i<len;i++){
                  Pair cur= q.poll();
                  int col= cur.idx;
                  levelMap.computeIfAbsent(col, k-> new ArrayList<>()).add(cur.node.val);

                  if(cur.node.left!=null) q.offer(new Pair(cur.node.left, col-1));
                  if(cur.node.right!=null) q.offer(new Pair(cur.node.right, col+1));
             }

             for(Map.Entry<Integer, List<Integer>> entry: levelMap.entrySet()){
                List<Integer> nodesAtcol= entry.getValue();
                Collections.sort(nodesAtcol);
                map.computeIfAbsent(entry.getKey(), k->new ArrayList<>()).addAll(nodesAtcol);
             }
        }
    }
}