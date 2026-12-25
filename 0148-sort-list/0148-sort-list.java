
class Solution {

    public ListNode sortList(ListNode head) {

        if(head == null || head.next == null) {
            return head;
        }

        ListNode middle = getmiddle(head);

        ListNode right = middle.next;
        middle.next = null;

        ListNode leftSorted = sortList(head);
        ListNode rightSorted = sortList(right);

        return merge2List(leftSorted, rightSorted);
    }

    public ListNode getmiddle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public ListNode merge2List(ListNode left, ListNode right) {

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while(left != null && right != null) {

            if(left.val <= right.val) {

                curr.next = left;
                left = left.next;
            }
            else {

                curr.next = right;
                right = right.next;
            }

            curr = curr.next;
        }

        if(left != null) {
            curr.next = left;
        }

        if(right != null) {
            curr.next = right;
        }

        return dummy.next;
    }
}
