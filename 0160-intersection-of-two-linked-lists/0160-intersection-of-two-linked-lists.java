public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }

        ListNode t1 = headA;
        ListNode t2 = headB;

        while (t1 != t2) {
            // Move forward, or jump to the other list's head if at null
            t1 = (t1 == null) ? headB : t1.next;
            t2 = (t2 == null) ? headA : t2.next;
        }

        // Either the intersection node, or null if there is no intersection
        return t1;
    }
}