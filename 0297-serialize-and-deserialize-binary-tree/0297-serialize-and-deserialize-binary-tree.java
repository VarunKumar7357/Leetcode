/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null){
            return "";
        }

        StringBuilder sb= new StringBuilder();
        Queue<TreeNode> q= new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int len= q.size();

            for(int i=0;i<len;i++){
                TreeNode cur= q.poll();
                if(sb.length()>0){
                    sb.append(",");
                }
                if(cur==null){
                    sb.append('n');
                }
                else{
                    sb.append(cur.val);
                    q.offer(cur.left);
                    q.offer(cur.right);
                }
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data==null || data.isEmpty()) return null;

        String[] parts= data.split(",");

        TreeNode root= new TreeNode(Integer.parseInt(parts[0]));
        Queue<TreeNode> q= new LinkedList<>();
        q.offer(root);
        int i=1;

        while(!q.isEmpty() && i<parts.length){
             TreeNode parent= q.poll();
             
             if(i<parts.length && !parts[i].equals("n")){
                TreeNode left= new TreeNode(Integer.parseInt(parts[i]));
                parent.left=left;
                q.offer(left);
             }
             i++;

             if(i<parts.length && !parts[i].equals("n")){
                TreeNode right= new TreeNode(Integer.parseInt(parts[i]));
                parent.right=right;
                q.offer(right);
             }
             i++;

        }
        return root;
        
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));