/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }

        helper(head);
        
        Node cur= head;

        while(cur!=null){
           if(cur.random!=null){
              cur.next.random= cur.random.next;
           }
           cur=cur.next.next;
        }
        
        Node ori= head;
        Node copyHead= head.next;
        Node copy=copyHead;

        while(ori!=null){
            ori.next=ori.next.next;
            if(copy.next!=null){
                copy.next=copy.next.next;
            }
            ori=ori.next;
            copy=copy.next;
        }
        return copyHead;
    }

    public void helper(Node head){

        if(head==null){
            return ;
        }
           Node node = new Node(head.val);
           node.next= head.next;
           head.next=node;
            helper(node.next);
    }
}