package DataStructures.HashMap;
import java.util.*;

public class MyHashMap {

    private Node[] bucket;
    private int capacity = 10;
    private int size;

    // private static final double LOAD_FACTOR = 0.75;
    
    public MyHashMap() {
        bucket = new Node[capacity];
    }

    static class Node {
        Object key;
        Object value;
        int hash;
        Node next;

        public Node(Object key, Object value) {
            this.key = key;
            this.value = value;
            hash = (key == null) ? 0 : key.hashCode();
        }
    }

    // Helper methods

    private Node getNode(Object key) {
        int hash = Objects.hashCode(key);
        int bucketIndex = Math.floorMod(hash, capacity);

        Node curr = bucket[bucketIndex];

        while (curr != null) {
            if (curr.hash == hash && Objects.equals(curr.key, key)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    // Public APIs

    public void put(Object key, Object value) {
        int hash = (key == null) ? 0 : key.hashCode();
        int bucketIndex = Math.floorMod(hash, capacity);

        // Case 1: Empty bucket
        if (bucket[bucketIndex] == null) {
            bucket[bucketIndex] = new Node(key, value);
            size++;
            return;
        }

        Node curr = bucket[bucketIndex];
        while (true) {

            // Case 2.1: Existing key -> Update value
            if (curr.hash == hash && Objects.equals(curr.key, key)) {
                curr.value = value;
                return;
            }

            // Case 2.2: End of linked list -> Insert
            if (curr.next == null) {
                curr.next = new Node(key, value);
                size++;
                return;
            }
            curr = curr.next;
        }
    }

    public Object get(Object key) {
        /* This method returns null when: 
            1. The key doesn't exist.
            2. The key exists, but its curr.value is null.  */

        Node node = getNode(key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(Object key) {
        return getNode(key) != null;
    }


    public Object remove(Object key) {
        int hash = Objects.hashCode(key);
        int bucketIndex = Math.floorMod(hash, capacity);

        Node curr = bucket[bucketIndex];
        Node prev = null;

        while (curr != null) {
            if (curr.hash == hash && Objects.equals(curr.key, key)) {

                // Case 1: Key at head
                if (prev == null) bucket[bucketIndex] = curr.next;

                // Case 2: Key at middle or end
                else prev.next = curr.next;
                
                size--;
                return curr.value;
            }
            prev = curr;
            curr = curr.next;
        }
        // Case 3: Key doesn't exist
        return null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
