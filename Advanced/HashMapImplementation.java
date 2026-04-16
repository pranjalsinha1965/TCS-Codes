package Advanced;

class MyHashMap {
    private static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value)
        {
            this.key = key;
            this.value = value;
        }
    }

    private static final int SIZE = 16;
    private Node[] buckets;

    public MyHashMap() {
        buckets = new Node[SIZE];
    }
    private int getBucketIndex(int key)
    {
        return key % SIZE;
    }
    public void put(int key, int value)
    {
        int index = getBucketIndex(key);
        Node head = buckets[index];

        Node curr = head;
        while (curr != null)
        {
            if (curr.key == key)
            {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = head;
        buckets[index] = newNode;
    }
    public int get(int key)
    {
        int index = getBucketIndex(key);
        Node curr = buckets[index];

        while (curr != null)
        {
            if (curr.key == key)
            {
                return curr.value;
            }
            curr = curr.next;
        }
        return -1;
    }
    public void remove(int key)
    {
        int index = getBucketIndex(key);
        Node curr = buckets[index];
        Node prev = null;

        while (curr != null)
        {
             if (curr.key == key)
             {
                if(prev == null)
                {
                    buckets[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
             }
             prev = curr;
             curr = curr.next;
        }
    }
    public static void main(String[] args)
    {
        MyHashMap map = new MyHashMap();
        map.put(1, 10);
        map.put(2, 20);
        map.put(3, 30);

        System.out.println(map.get(1));

        map.remove(1);
        System.out.println(map.get(1));
    }
}