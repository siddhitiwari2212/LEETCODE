class Solution {
    public ListNode reverseList(ListNode head) {
       ListNode a=null;
       ListNode b=head;
       ListNode c=null;

       while(b!=null){
        c=b.next;
        b.next=a;
        a=b;
        b=c;
       } 
        return a;
    }
}