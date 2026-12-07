class Node{
    int key;
    int val;

    Node next;
    Node prev;
    public Node(int key, int value){
        this.key = key;
        this.val = value;

        this.next = null;
        this.prev = null;
    }
}

class LRUCache {
    private int cap;
    private HashMap<Integer, Node> mp;
    private Node left;
    private Node right;


    public LRUCache(int capacity) {
        this.cap = capacity;
        this.mp = new HashMap<>();
        this.left = new Node(0,0);
        this.right = new Node(0,0);

        this.left.next = this.right;
        this.right.prev = this.left;
    }
    
    public void remove(Node node){
        Node p = node.prev;
        Node n = node.next;

        p.next = n;
        n.prev = p;
    }

    public void insert(Node node){
        Node p = right.prev;
        p.next = node;
        node.prev = p;
        node.next = right;
        right.prev = node;
    }

    public int get(int key) {
        if(!mp.containsKey(key)) return -1;

        Node node = mp.get(key);
        remove(node);
        insert(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            remove(mp.get(key));
        }

        Node newNode = new Node(key, value);
        mp.put(key, newNode);
        insert(newNode);

        if(mp.size() > cap){
            Node lru = left.next;
            remove(lru);
            mp.remove(lru.key);
        }
    }
}
