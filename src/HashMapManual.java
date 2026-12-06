public final class HashMapManual<K, V> {
    private static final int INITIAL_CAPACITY = 16;

    private Entry<K, V>[] buckets = newBuckets(INITIAL_CAPACITY);
    private int size;

    private static final class Entry<K, V> {
        final K key;
        final int hash;
        V value;
        Entry<K, V> next;

        Entry(K key, int hash, V value, Entry<K, V> next) {
            this.key = key;
            this.hash = hash;
            this.value = value;
            this.next = next;
        }
    }

    public int size() {
        return size;
    }

    public boolean containsKey(K key) {
        return findEntry(key, hash(key)) != null;
    }

    public V get(K key) {
        Entry<K, V> entry = findEntry(key, hash(key));
        return entry == null ? null : entry.value;
    }

    public V put(K key, V value) {
        int hash = hash(key);
        Entry<K, V> existing = findEntry(key, hash);
        if (existing != null) {
            V previous = existing.value;
            existing.value = value;
            return previous;
        }

        if (size >= buckets.length - buckets.length / 4) {
            resize();
        }

        int index = bucketIndex(hash, buckets.length);
        buckets[index] = new Entry<>(key, hash, value, buckets[index]);
        size++;
        return null;
    }

    public V remove(K key) {
        int hash = hash(key);
        int index = bucketIndex(hash, buckets.length);
        Entry<K, V> previous = null;
        Entry<K, V> entry = buckets[index];

        while (entry != null) {
            if (matches(entry, key, hash)) {
                if (previous == null) {
                    buckets[index] = entry.next;
                } else {
                    previous.next = entry.next;
                }
                size--;
                return entry.value;
            }
            previous = entry;
            entry = entry.next;
        }
        return null;
    }

    private Entry<K, V> findEntry(K key, int hash) {
        int index = bucketIndex(hash, buckets.length);
        for (Entry<K, V> entry = buckets[index]; entry != null; entry = entry.next) {
            if (matches(entry, key, hash)) {
                return entry;
            }
        }
        return null;
    }

    private boolean matches(Entry<K, V> entry, K key, int hash) {
        return entry.hash == hash && (key == entry.key || (key != null && key.equals(entry.key)));
    }

    private void resize() {
        Entry<K, V>[] expanded = newBuckets(buckets.length * 2);
        for (Entry<K, V> head : buckets) {
            Entry<K, V> entry = head;
            while (entry != null) {
                Entry<K, V> next = entry.next;
                int index = bucketIndex(entry.hash, expanded.length);
                entry.next = expanded[index];
                expanded[index] = entry;
                entry = next;
            }
        }
        buckets = expanded;
    }

    private static int hash(Object key) {
        int hash = key == null ? 0 : key.hashCode();
        return hash ^ (hash >>> 16);
    }

    private static int bucketIndex(int hash, int capacity) {
        return hash & (capacity - 1);
    }

    @SuppressWarnings("unchecked")
    private Entry<K, V>[] newBuckets(int capacity) {
        return (Entry<K, V>[]) new Entry<?, ?>[capacity];
    }
}
