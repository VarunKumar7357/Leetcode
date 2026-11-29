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
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode dummy= new ListNode(0);
        dummy.next=head;

        HashMap<Integer, ListNode > map = new HashMap<>();
        int prefixSum=0;

        for(ListNode cur=dummy; cur!=null; cur=cur.next){
            prefixSum+=cur.val;
            map.put(prefixSum, cur);
        }
        
        prefixSum=0;
        
        for(ListNode cur=dummy; cur!=null;cur=cur.next){
            prefixSum+=cur.val;
            cur.next=map.get(prefixSum).next;
        }

        return dummy.next;
    }
}