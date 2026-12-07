class Node{
    int val;
    int key;
    Node prev;
    Node next;
    public Node(int val,int key){
        this.val=val;
        this.key=key;
    }
}
class LRUCache {
    //use hashmap for fast retrival -> get in O(1)
    //use dll also..idea is -> from head to tail -> most recent to least recent
    //so when a opr is perfomred, add that node to head...
    //on capacity exceeds delete tail since its least recent
    //main idea : most recent at head leat recetn at tail
    //use hashmap to stopre nodes for fast retrival,
    //dll is apt since to dlete tail i need to be at tail -1...so haev tail pointer admve it o prev is best and 1 complecity
    HashMap<Integer,Node> pr=new HashMap<>();
    Node head=null;
    Node tail=null;
    int n;
    public LRUCache(int capacity) {
        this.n=capacity;
    }
    
    public int get(int key) {
        if(pr.get(key)!=null){
            changeLink(pr.get(key));
            makeitasHead(pr.get(key));
            return pr.get(key).val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(pr.get(key)!=null){
            Node temp=pr.get(key);
            changeLink(temp);
            makeitasHead(temp);
            temp.val=value;
        }
        else{
            if(pr.size()==n){
                deleteTail();
                
            }
            Node temp=new Node(value,key);
                makeitasHead(temp);
                pr.put(key,temp);
        }
    }
    public Node makeitasHead(Node temp){
        if(temp==head){
            head=temp;
            return temp;
        }
        if(head==null){
            head=temp;
            tail=temp;
            return head;
        }
        if(temp==tail){
            tail=tail.prev;
            tail.next=null;
            temp.prev=null;
        }
        temp.next=head;
        head.prev=temp;
        head=temp;
        return head;
    }
    public Node changeLink(Node temp){
        if(temp==head){
            return temp;
        }
        if(temp==tail){
            tail=temp.prev;
            temp.prev=null;
            tail.next=null;
            return temp;
        }
        temp.prev.next=temp.next;
        temp.next.prev=temp.prev;
        temp.next=null;
        temp.prev=null;
        return temp;
    }
    public Node deleteTail(){
        pr.remove(tail.key);
        tail=tail.prev;
        if(tail!=null){
            tail.next=null;
        }
        else{
            head=null;
        }
        return tail;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */