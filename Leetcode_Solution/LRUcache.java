package Leetcode_Solution;
import java.util.HashMap;

public class LRUcache {
    Node head =new Node(-1,-1), tail = new Node(-1,-1);
    HashMap<Integer,Node> hash = new HashMap<>();
    int capacity;

    private class Node{
        int value, key;
        Node nxt, prv;
        Node(int _key,int _value) { this.value =_value; this.key = _key;}
    }

    public LRUcache(int _capacity){
        this.capacity = _capacity;
        head.prv = null;
        head.nxt = tail;
        tail.prv = head;
        tail.nxt = null;
    }

    public int get(int key) {
        if (hash.containsKey(key)) {
            Node node = hash.get(key);
            remove(node);
            insert(node);
            return node.value;
        } else {
            return -1;
        }
    }

    public void put(int key,int value){
        if(hash.containsKey(key)){
          remove(hash.get(key));
        }
        if(hash.size()==capacity){
            remove(tail.prv);
        }
        insert(new Node(key, value));
    }

    private void remove(Node node){
        hash.remove(node.key);
        node.prv.nxt=node.nxt;
        node.nxt.prv=node.prv;
    }

    private void insert(Node node){
        hash.put(node.key,node);
        node.nxt = head.nxt;
        node.nxt.prv = node;
        head.nxt =node;
        node.prv = head;
    }
    
    public static void main(String[] args){
     LRUcache lru = new LRUcache(5);
     lru.put(2,6);
     lru.put(1, 1); // cache is {1=1}
     lru.put(2, 2); // cache is {1=1, 2=2}
     lru.get(1);    // return 1
     lru.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
     lru.get(2);    // returns -1 (not found)
     lru.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
     lru.get(1);    // return -1 (not found)
     lru.get(3);    // return 3
     lru.get(4);    // return 4
    }
}
