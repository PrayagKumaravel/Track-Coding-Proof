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
 class Pair{
    int val;
    ListNode curr;
    public Pair(int val,ListNode curr){
        this.val=val;
        this.curr=curr;
    }
 }
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Pair> pr=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        for(ListNode x:lists){
            if(x!=null){
                pr.offer(new Pair(x.val,x));
            }
        }
        ListNode dummy=new ListNode(-1);
        ListNode ans=dummy;
        while(!pr.isEmpty()){
            Pair polled=pr.poll();
            if(polled.curr.next!=null){
                pr.offer(new Pair(polled.curr.next.val,polled.curr.next));
            }
            ans.next=polled.curr;
            ans=ans.next;
        }
        return dummy.next;
    }
}