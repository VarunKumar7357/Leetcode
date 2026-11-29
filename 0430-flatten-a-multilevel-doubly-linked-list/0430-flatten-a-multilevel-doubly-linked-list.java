/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {

    Node prev;

    public Node flatten(Node head) {
         if(head==null){
            return null;
         }
          
          Node result = new Node(0);
          prev=result;
          flat(head);
          result.next.prev=null;
          return result.next;
        
    }

    public void  flat(Node curr){

        if(curr==null){
            return;
        }

       Node nextNode= curr.next;
       Node childNode= curr.child;

       prev.next=curr;
       curr.prev=prev;
       curr.child=null;
       prev=curr;
       
       flat(childNode);
       flat(nextNode);
       
    }
}