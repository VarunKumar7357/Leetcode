/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy= new ListNode(0);
        ListNode res= dummy;
        int sum=0;
        ListNode cur=head;

        while(cur.next!=null){
            if(cur.val==0){
                cur=cur.next;
                while(cur.val!=0 && cur.next!=null){
                      sum+=cur.val;
                      cur=cur.next;
                }
                ListNode N= new ListNode(sum);
                sum=0;
                res.next=N;
                res=res.next;
            }
        }
        return dummy.next;
    }
}