class Pair{
    int key;
    int val;
    int time;
    public Pair(int key,int val,int time){
        this.key=key;
        this.val=val;
        this.time=time;
    }
}
class LRUCache {
    //brute
    int count=0;
    int size=0;
    int k=0;
    Pair[] arr;
    public LRUCache(int capacity) {
        arr=new Pair[capacity];
    }
    
    public int get(int key) {
        
        for(int i=0;i<arr.length;i++){
            Pair curr=arr[i];
            if(curr==null){
                continue;
            }
            if(curr.key==key){
                count++;
                curr.time=count;
                return curr.val;
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {
        int min=Integer.MAX_VALUE;
        int index=-1;
        for(int i=0;i<arr.length;i++){
            Pair curr=arr[i];
            if(curr==null){
                continue;
            }
            if(curr.key==key){
                count++;
                curr.time=count;
                curr.val=value;
                return;
            }
            if(curr.time<min){
                min=curr.time;
                index=i;
            }
        }
        if(size==arr.length){
            count++;
            arr[index]=new Pair(key,value,count);
            return;
        }
        count++;
        size++;
        arr[k]=new Pair(key,value,count);
        k++;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */