/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
        Node temp=head;
        while(temp!=null){
            Node newNode=new Node(temp.val);
            newNode.next=temp.next;
            temp.next=newNode;
            temp=temp.next.next;
        }
        //original -> duplicate\
        temp=head;
        while(temp!=null){
            Node dummy=temp.next;
            dummy.random=temp.random!=null?temp.random.next:temp.random;
            temp=temp.next.next;
        }
        Node dummy=head.next;
        Node temp1=dummy;
        temp=head;
        while(temp!=null){
            temp.next=temp1.next;
            temp1.next=temp1.next!=null?temp1.next.next:null;
            temp1=temp1.next;
            temp=temp.next;
        }
        return dummy;
    }
}