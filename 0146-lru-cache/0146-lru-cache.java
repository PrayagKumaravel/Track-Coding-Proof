class Node{
    int val;
    int key;
    Node prev;
    Node next;
    public Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
//head to tai l-> most to leat
class LRUCache {
    Node head=null;
    Node tail=null;
    HashMap<Integer,Node> pr=new HashMap<>();
    int n;
    public LRUCache(int capacity) {
        this.n=capacity;
    }
    
    public int get(int key) {
        Node temp=pr.get(key);
        if(temp!=null){
            changelinkandhead(temp);
            return temp.val;
        }
        return -1;
    }
    //put incoming at front since its most recent
    public void put(int key, int value) {
        Node temp=pr.get(key);
        if(temp!=null){
            //already exits
            //change value-> change link -> make it as head
            temp.val=value;
            changelinkandhead(temp);
        }
        else{
            //dosnt exits already
            //capacity reached
            if(n==pr.size()){
                deletetail();
            }
            temp=new Node(key,value);
            changelinkandhead(temp);
        }
        pr.put(key,temp);
    }
    public void changelinkandhead(Node temp){
        if(head==temp){
            return;//since no need to change head
        }
        if(head==null){
            head=temp;
            tail=temp;
            return;
        }
        if(temp==tail){
            tail=tail.prev;
        }
        Node prevNode=temp.prev;
        Node nextNode=temp.next;
        if(prevNode!=null){
            prevNode.next=nextNode;
        }
        if(nextNode!=null){
            nextNode.prev=prevNode;
        }
        temp.next=head;
        temp.prev=null;
        head.prev=temp;
        head=temp;
    }
    public void deletetail(){
        pr.remove(tail.key);//delet curr tail from map
        if(tail==head){
            head=tail=null;
            return;
        }
        tail=tail.prev;
        tail.next=null;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */