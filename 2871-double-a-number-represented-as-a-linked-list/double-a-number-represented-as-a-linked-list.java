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
    public ListNode doubleIt(ListNode head) {
        Deque<Integer>st=new ArrayDeque<>();
        int carry=0;
        ListNode curr=head;
        while(curr!=null){
            st.push(curr.val);
            curr=curr.next;
        }
        head=null;
        while(!st.isEmpty() || carry!=0){
            if(!st.isEmpty()){
                carry+=st.pop()*2;
            }
            int add=carry%10;
            carry/=10;

            ListNode ans = new ListNode(add);
            ans.next=head;
            head=ans;
        }
        return head;
    }
}