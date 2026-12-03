package DSA;

import java.util.HashMap;
import java.util.Map;

public class ViaDLL {

    // Doubly Linked List Node
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head; // Dummy head (Most Recently Used side)
    private final Node tail; // Dummy tail (Least Recently Used side)

    public ViaDLL(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        // Initialize dummy head and tail to avoid null checks
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1; // Key not found
        }
        Node node = map.get(key);
        remove(node);
        insertAtFront(node); // Move to MRU position
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node existingNode = map.get(key);
            existingNode.value = value;
            remove(existingNode);
            insertAtFront(existingNode);
        } else {
            if (map.size() == capacity) {
                // Evict Least Recently Used (node right before dummy tail)
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            insertAtFront(newNode);
            map.put(key, newNode);
        }
    }

    // Helper: Unlink a node from the doubly linked list
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Helper: Insert a node right after dummy head (MRU position)
    private void insertAtFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        ViaDLL cache = new ViaDLL(2);

        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println("Get 1: " + cache.get(1)); // returns 10 (1 becomes MRU)

        cache.put(3, 30); // evicts key 2
        System.out.println("Get 2: " + cache.get(2)); // returns -1 (not found)

        cache.put(4, 40); // evicts key 1
        System.out.println("Get 1: " + cache.get(1)); // returns -1 (not found)
        System.out.println("Get 3: " + cache.get(3)); // returns 30
        System.out.println("Get 4: " + cache.get(4)); // returns 40
    }
}
