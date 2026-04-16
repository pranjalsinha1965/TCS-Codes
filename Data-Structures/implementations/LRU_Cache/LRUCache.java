package implementations.LRU_Cache;

public class LRUCache {
    private int capacity;
        private java.util.LinkedHashMap<Integer, Integer> cache;
        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.cache = new java.util.LinkedHashMap<Integer, Integer>(capacity, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(java.util.Map.Entry<Integer, Integer> eldest) {
                    return size() > LRUCache.this.capacity;
                }
            };
        }
}
