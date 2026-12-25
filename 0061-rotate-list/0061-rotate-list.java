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
    public ListNode rotateRight(ListNode head, int k) {
       
       //edge case

       if(head==null||head.next==null||k==0){
         return head;
       }

     //find length and tail
       ListNode tail=head;
       int length=1;
       while(tail.next!=null){
         length+=1;
         tail=tail.next;
       }
        
       //for k>=length
        k=k%length;
        if(k==0){
             return head;
        }
      
      //circular
        tail.next=head;

        ListNode newLastNode=findNthNode(head,length-k);
        
        head=newLastNode.next;
        newLastNode.next=null;

        return head;
  
    }

    public ListNode findNthNode(ListNode head,int pos){

        int count=1;
        ListNode temp=head;

        while(temp!=null){

            if(count==pos){
            return temp;
        }
            count+=1;
            temp=temp.next;
        }

        return temp;
        
    }
}