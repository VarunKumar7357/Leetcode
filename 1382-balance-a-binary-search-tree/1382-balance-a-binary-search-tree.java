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
    public TreeNode balanceBST(TreeNode root) {
        List<TreeNode> sortedList= new ArrayList<>();
        inorder(root, sortedList);
       return isbalanced(sortedList, 0, sortedList.size()-1);
    }

    public void inorder(TreeNode root, List<TreeNode> list){
        if(root==null){
            return;
        }
        inorder(root.left, list);
        list.add(root);
        inorder(root.right, list);
    }

    public TreeNode isbalanced(List<TreeNode> list, int left, int right){
        if(left>right){
            return null;
        }

        int mid= left+(right-left)/2;
        TreeNode root= list.get(mid);

        root.left= isbalanced(list, left, mid-1);
        root.right= isbalanced(list, mid+1, right);

        return root;
    }
}