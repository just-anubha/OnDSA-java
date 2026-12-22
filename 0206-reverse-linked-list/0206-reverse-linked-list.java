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
    public ListNode reverseList(ListNode head) {

        ListNode Current=head;
        ListNode prev=null;

        while(Current!=null){
           
           ListNode temp=Current.next;
            Current.next=prev;
            prev=Current;
            Current=temp;
        }

        return prev;
        
    }
}