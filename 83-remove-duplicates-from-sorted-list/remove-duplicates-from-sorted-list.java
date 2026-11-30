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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode dummy=new ListNode(-1);
        ListNode curr=head;
        ListNode tail=dummy;
        tail.next=curr;
        tail=tail.next;
        ListNode ptr=head.next;
        while(ptr!=null){
            if(ptr.val==tail.val){
                ptr=ptr.next;
            }else{
                tail.next=ptr;
                tail=tail.next;
                ptr=ptr.next;
            }
        }
        tail.next=null;
        return dummy.next;
    }
}