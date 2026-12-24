class Solution {
    public boolean isPalindrome(ListNode head) {

        ListNode temp = head;
        int count = 0;                 // added int count = 0;

        while (temp != null) {
            count += 1;
            temp = temp.next;
        }

        int mid = count / 2;
        temp = head;                   // reset temp back to head

        while (mid > 0) {              // fixed: can't compare temp.next >= mid
            temp = temp.next;
            mid--;
        }

        ListNode head1 = reverse(temp); // call your reverse on temp
        temp = head;                    // reset temp to compare from start

        while (head1 != null) {
            if (temp.val != head1.val) {
                return false;
            }
            temp = temp.next;
            head1 = head1.next;
        }

        return true;
    }

    public ListNode reverse(ListNode head1) { // changed void -> ListNode
        ListNode prev = null;
        ListNode curr = head1;                // changed head -> head1

        while (curr != null) {
            ListNode front = curr.next;       // moved inside the loop
            curr.next = prev;
            prev = curr;
            curr = front;
        }
        return prev;
    }
}