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
        if(head==null){
            return head;
        }
        int n=size(head);
        //kth element from last
        //x =x-k + k ..let some opne travel k first then i will join them to travel x-k automaticlly
        k=k%n;
        if(k==0){
            return head;
        }
        ListNode temp=head;
        int count=1;
        while(count<k && temp!=null){
            temp=temp.next;
            count++;
        }
        temp=temp.next;
        ListNode temp2=head;
        while(temp.next!=null){
            temp=temp.next;
            temp2=temp2.next;
        }
        ListNode after=temp2.next;
        temp2.next=null;
        temp.next=head;
        head=after;
        return head;
    }
    public int size(ListNode temp){
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
}