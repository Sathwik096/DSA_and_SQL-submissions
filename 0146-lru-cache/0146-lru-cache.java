class LRUCache {
    static class Node {
        int key , value ;
        Node next ;
        Node prev ;
        Node(int k,int v){
            key = k;
            value = v;
        }
    }

    int capacity ;
    HashMap<Integer,Node> map;
    static Node head = new Node(-1,-1);
    static Node tail = new Node(-1,-1);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head.next = tail;
        tail.prev = head;
    }
    
    public static void addFirst(Node newNode){
        Node cur = head.next;
        head.next = newNode;
        newNode.prev = head;
        newNode.next = cur;
        cur.prev = newNode;
    }

    public static void deleteNode(Node cur){
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
    }

    public int get(int key) {
        if(map.size() < 1 || !map.containsKey(key)){
            return -1;
        }
        Node cur = map.get(key);
        deleteNode(cur);
        addFirst(cur);
        return cur.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
                Node cur = map.get(key);
                cur.value = value;
                deleteNode(cur);
                addFirst(cur);
        }
        else{
            if(map.size() == capacity){
                map.remove(tail.prev.key);
                deleteNode(tail.prev);
            }
            Node cur = new Node(key,value);
            addFirst(cur);
            map.put(key,cur);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */