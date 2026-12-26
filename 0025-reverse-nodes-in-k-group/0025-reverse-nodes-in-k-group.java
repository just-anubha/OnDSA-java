
class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        ListNode prev = null;

        while(temp != null) {

            ListNode knode = findkthnode(temp, k);

            if(knode == null) {
                if(prev != null) {
                    prev.next = temp;
                }
                break;
            }

            ListNode nextNode = knode.next;
            knode.next = null;

            ListNode newNode = reverse(temp);

            if(temp == head) {
                head = newNode;
            }
            else {
                prev.next = newNode;
            }

            prev = temp;
            temp = nextNode;
        }

        return head;
    }

    public ListNode findkthnode(ListNode head, int k) {

        ListNode temp = head;
        int count = 1;

        while(temp != null) {

            if(count == k) {
                return temp;
            }

            count++;
            temp = temp.next;
        }

        return null;
    }

    public ListNode reverse(ListNode head) {

        ListNode curr = head;
        ListNode prev = null;

        while(curr != null) {

            ListNode front = curr.next;
            curr.next = prev;

            prev = curr;
            curr = front;
        }

        return prev;
    }
}
