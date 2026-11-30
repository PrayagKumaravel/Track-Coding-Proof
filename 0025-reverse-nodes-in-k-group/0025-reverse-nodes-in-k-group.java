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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode prev=null;
        ListNode temp=head;
        while(temp!=null){
            ListNode kth=traverse(temp,k);
            if(kth==null){
                if(prev!=null){//since whsat if ll is size 2 and k is 5 the prev is null 
                    prev.next=temp;
                }
                break;
            }
            ListNode after=kth.next;
            kth.next=null;
            ListNode reversedhead=reverse(temp,null);
            if(temp==head){
                head=reversedhead;
            }
            if(prev!=null){
                prev.next=reversedhead;
            }
            prev=temp;
            temp=after;
        }
        return head;
    }
    public ListNode traverse(ListNode temp,int k){
        int count=1;
        while(count<k && temp!=null){
            temp=temp.next;
            count++;
        }
        return temp;
    }
    public ListNode reverse(ListNode temp,ListNode prev){

        if(temp==null){
            return prev;
        }
        ListNode after=temp.next;
        temp.next=prev;
        return reverse(after,temp);
    }
}