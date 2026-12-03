package DSA;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LRUCache(int capacity) {
        // accessOrder = true -> most recently used items go to the end
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        // Remove the eldest (LRU) entry when size exceeds capacity
        return size() > capacity;
    }

    public static void main(String[] args) {
        // Create an LRUCache with a capacity of 3
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");
        System.out.println("Initial Cache: " + cache); // {1=One, 2=Two, 3=Three}

        // Access key 1, making it the most recently used
        cache.get(1);
        System.out.println("After accessing 1: " + cache); // {2=Two, 3=Three, 1=One}

        // Add key 4; key 2 is the least recently used and will be evicted
        cache.put(4, "Four");
        System.out.println("After adding 4 (2 evicted): " + cache); // {3=Three, 1=One, 4=Four}

        // Check if key 2 still exists
        System.out.println("Get key 2: " + cache.get(2)); // null
    }
}
