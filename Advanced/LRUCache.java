package Advanced;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class LRUCache<K, V> {
    private final int capacity;
    private final ConcurrentHashMap<K, V> cache;
    private final ConcurrentLinkedDeque<K> accessOrder;
    private final ReentrantLock lock = new ReentrantLock();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new ConcurrentHashMap<>();
        this.accessOrder = new ConcurrentLinkedDeque<>();
    }
    public V get(K key)
    {
        lock.lock();
        try {
            V value = cache.get(key);
            if (value != null)
            {
                accessOrder.remove(key);
                accessOrder.addFirst(key);
            }
            return value;
        } finally {
            lock.unlock();
        }
    }
    public void put(K key, V value)
    {
        lock.lock();
        try {
            if (cache.containsKey(key))
            {
                cache.put(key, value);
                accessOrder.remove(key);
                accessOrder.addFirst(key);
            } else {
                if (cache.size() >= capacity)
                {
                    K lruKey = accessOrder.pollLast();
                    if (lruKey != null)
                    {
                        cache.remove(lruKey);
                    }
                }
                cache.put(key, value);
                accessOrder.addFirst(key);
            }
        } finally {
            lock.unlock();
        }
    }
    public static void main(String[] args) throws InterruptedException
    {
        LRUCache<String, String> cache = new LRUCache<>(3);
        ExecutorService executor = Executors.newFixedThreadPool(5);
        for (int i=1; i<=5; i++)
        {
            int threadId = i;
            executor.submit(() -> {
                String key = "key" + threadId;
                cache.put(key, "value" + threadId);
                System.out.println("Thread-" + threadId + " put " + key);
                for(int j=1; j<=5; j++)
                {
                    String k = "key" + j;
                    String value = cache.get(k);
                    System.out.println("Thread-" + threadId + " got " + k + ": " + value);

                }
            });
        }
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
