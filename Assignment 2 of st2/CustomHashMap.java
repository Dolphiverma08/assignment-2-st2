import java.util.*;

class CustomHashMap<K, V> {
    private final int SIZE = 10;
    private List<Entry<K, V>>[] table;

    static class Entry<K, V> {
        K key;
        V value;
        Entry(K k, V v) { key = k; value = v; }
    }

    @SuppressWarnings("unchecked")
    CustomHashMap() {
        table = new List[SIZE];
        for (int i = 0; i < SIZE; i++)
            table[i] = new LinkedList<>();
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    void put(K key, V value) {
        int index = hash(key);
        for (Entry<K, V> e : table[index]) {
            if (e.key.equals(key)) { e.value = value; return; }
        }
        table[index].add(new Entry<>(key, value));
    }

    V get(K key) {
        int index = hash(key);
        for (Entry<K, V> e : table[index]) {
            if (e.key.equals(key)) return e.value;
        }
        return null;
    }

    void remove(K key) {
        int index = hash(key);
        table[index].removeIf(e -> e.key.equals(key));
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println("Value of A: " + map.get("A"));
        map.remove("B");
        System.out.println("Value of B: " + map.get("B"));
    }
}
