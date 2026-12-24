class Solution {
    public ListNode deleteMiddle(ListNode head) {
        // Edge case: 0 or 1 node
        if (head == null || head.next == null) {
            return null;
        }

        ListNode temp = head;
        int count = 0;

        while (temp != null) {
            temp = temp.next;
            count += 1;
        }

        int mid = count / 2;
        temp = head; // reuse temp, don't redeclare

        // Stop one node BEFORE the middle
        while (mid > 1) {
            temp = temp.next;
            mid--;
        }

        temp.next = temp.next.next;

        return head;
    }
}