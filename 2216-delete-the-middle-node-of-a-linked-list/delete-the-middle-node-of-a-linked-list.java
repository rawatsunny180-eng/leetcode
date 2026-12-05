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
    public ListNode deleteMiddle(ListNode head) {
        int len=0;
        ListNode curr=head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }
        if(len==2){
            head.next=null;
            return head;
        }else if(len==1){
            head=null;
            return head;
        }
        curr=head;
        for(int i=1;i<len/2;i++){
            curr=curr.next;
        }
        curr.next=curr.next.next;
        return head;
    }
}