package DataStructures.HashMap;
import java.util.*;

public class MyHashMap {

    private Node[] bucket;
    private int capacity = 8;
    private int size;

    private static final float LOAD_FACTOR = 0.75f;
    private int threshold;
    
    public MyHashMap() {
        bucket = new Node[capacity];
        threshold = (int) (capacity * LOAD_FACTOR);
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

    private void resize() {
        capacity *= 2;
        Node[] newBucket = new Node[capacity];

        for (Node head : bucket) {
            Node curr = head;

            while (curr != null) {
                Node next = curr.next;

                int newIndex = Math.floorMod(curr.hash, capacity);

                curr.next = newBucket[newIndex];
                newBucket[newIndex] = curr;

                curr = next;
            }
        }

        bucket = newBucket;
        threshold = (int) (capacity * LOAD_FACTOR);
    }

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

        // Case 1: Existing key -> Update
        Node existing = getNode(key);

        if (existing != null) {
            existing.value = value;
            return;
        }

        // Resize only for a new key
        if (size + 1 > threshold) {
            resize();
        }

        // Calculate index after resizing
        int hash = Objects.hashCode(key);
        int bucketIndex = Math.floorMod(hash, capacity);

        // Case 2: New key -> Insert at head
        Node newNode = new Node(key, value);
        newNode.next = bucket[bucketIndex];
        bucket[bucketIndex] = newNode;

        size++;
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
