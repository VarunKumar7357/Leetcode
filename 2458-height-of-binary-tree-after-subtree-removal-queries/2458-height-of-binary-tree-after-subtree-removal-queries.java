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
    int[] height= new int[100001];
    int[] depth= new int[100001];
    int[] max1= new int[100001];
    int[] max2= new int[100001];

    public int[] treeQueries(TreeNode root, int[] queries) {
           
           Arrays.fill(max1, -1);
           Arrays.fill(max2,-1);
           
           helper(root, 0);
           int[] ans= new int[queries.length];

           for(int i=0;i<ans.length;i++){
            int q=queries[i];
            int d= depth[q];
            int h= height[q];

            int bestRemainingnum= (h==max1[d])? max2[d] : max1[d];

            ans[i]=d+bestRemainingnum;

           }
           return ans;

    }

    public int helper(TreeNode root, int d){
        if(root==null){
            return -1;
        }

        depth[root.val]=d;
        int h= Math.max(helper(root.left,d+1), helper(root.right, d+1))+1;
        height[root.val]=h;

        if(h>max1[d]){
            max2[d]=max1[d];
            max1[d]=h;
        }
        else if(h>max2[d]){
             max2[d]=h;
        }

        return h;
    }
}