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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode dummy= new ListNode(0);
        dummy.next=list1;
        ListNode N= dummy.next;

        for(int i=0 ;i<b;i++){
              N=N.next;
        }

        ListNode slow= dummy.next;

        for(int i=1;i<a;i++){
            slow=slow.next;
        }

        slow.next=list2;

        while(slow.next!=null){
            slow=slow.next;
        }

        slow.next=N.next;
        
        return dummy.next;
    }
}