package Advanced;
// package IBM;

// import java.util.LinkedList;
// import java.util.List;

// public class CustomHashTable<K, V> {
//     // Inner class to store key-value pairs
//     private class Entry<K, V> {
//         K key;
//         V value;

//         Entry(K key, V value) {
//             this.key = key;
//             this.value = value;
//         }
//     }

//     // Array of linked lists to store entries (buckets)
//     private List<Entry<K, V>>[] buckets;
//     private int capacity;
//     private int size;

//     @SuppressWarnings("unchecked")
//     public CustomHashTable(int capacity) {
//         this.capacity = capacity;
//         this.buckets = new LinkedList[capacity];
//         for (int i = 0; i < capacity; i++) {
//             buckets[i] = new LinkedList<>();
//         }
//         this.size = 0;
//     }

//     // Hash function to determine the bucket index
//     private int getBucketIndex(K key) {
//         // Use the absolute value of the hash code to avoid negative indices
//         return Math.abs(key.hashCode()) % capacity;
//     }

//     /**
//      * Associates the specified value with the specified key in this map.
//      * If the map previously contained a mapping for the key, the old value is replaced.
//      */
//     public void put(K key, V value) {
//         int index = getBucketIndex(key);
//         List<Entry<K, V>> bucket = buckets[index];

//         // Check if the key already exists and update the value if it does
//         for (Entry<K, V> entry : bucket) {
//             if (entry.key.equals(key)) {
//                 entry.value = value;
//                 return;
//             }
//         }

//         // If the key doesn't exist, add a new entry
//         bucket.add(new Entry<>(key, value));
//         size++;
//     }

//     /**
//      * Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key.
//      */
//     public V get(K key) {
//         int index = getBucketIndex(key);
//         List<Entry<K, V>> bucket = buckets[index];

//         for (Entry<K, V> entry : bucket) {
//             if (entry.key.equals(key)) {
//                 return entry.value;
//             }
//         }

//         return null; // Key not found
//     }

//     /**
//      * Removes the mapping for a key from this map if it is present.
//      */
//     public V remove(K key) {
//         int index = getBucketIndex(key);
//         List<Entry<K, V>> bucket = buckets[index];

//         for (Entry<K, V> entry : bucket) {
//             if (entry.key.equals(key)) {
//                 V removedValue = entry.value;
//                 bucket.remove(entry); // Remove the entry from the linked list
//                 size--;
//                 return removedValue;
//             }
//         }

//         return null; // Key not found
//     }

//     public int size() {
//         return size;
//     }

//     // Main method for demonstration
//     public static void main(String[] args) {
//         CustomHashTable<String, Integer> map = new CustomHashTable<>(10);

//         // Put operations
//         map.put("One", 1);
//         map.put("Two", 2);
//         map.put("Three", 3);
//         map.put("One", 101); // Update operation

//         // Get operations
//         System.out.println("Value for 'One': " + map.get("One"));   // Expected: 101
//         System.out.println("Value for 'Two': " + map.get("Two"));   // Expected: 2
//         System.out.println("Value for 'Four': " + map.get("Four")); // Expected: null

//         // Remove operation
//         System.out.println("Removing 'Two', value was: " + map.remove("Two")); // Expected: 2
//         System.out.println("Value for 'Two' after removal: " + map.get("Two")); // Expected: null
        
//         System.out.println("Current size: " + map.size()); // Expected: 2
//     }
// }
