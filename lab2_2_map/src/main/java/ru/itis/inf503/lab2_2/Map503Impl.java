package ru.itis.inf503.lab2_2;

import list.dz.List503;

import java.util.Iterator;
import java.util.Objects;

public class Map503Impl<K, V> implements Map503<K, V>, Iterable<K> {

    @Override
    public Iterator<K> iterator() {
        return new Iterator<K>() {
            @Override
            public boolean hasNext() {
                return size < entries.length;
            }

            @Override
            public K next() {
                return (K)entries[current++];
            }
        };
    }


    class EntryImpl<K,V> implements Entry<K,V> {
        K key;
        V value;

        public K getKey(){
            return key;
        };

        public V getValue(){
            return value;
        }

        public EntryImpl(K key, V value) {
            key = this.key;
            value = this.value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || !o.getClass().equals(EntryImpl.class)) {
                return false;
            }
            EntryImpl p = (EntryImpl) o;

            return this.key.equals(p.key) && this.value == p.value;
        }

        @Override
        public int hashCode() {
            return Objects.hash(key, value);
        }
    }


    private Entry<K, V>[] entries = new Entry[10];
    private int size = 0;
    private int current = 0;

    private int contains(K key) {
        for(int i = 0; i<size; i++) {
            if (entries[i].getKey().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void put(K key, V value) {
        int index;
        if((index = contains(key)) >= 0) {
            entries[index].getValue();
        } else{
            if(size == entries.length) {
                Entry<K, V> temp[] = new Entry[entries.length*2];
                System.arraycopy(entries, 0, temp, 0, size);
                entries = temp;
            }
            entries[size++] = new EntryImpl<>(key, value);
        }
    }

    @Override
    public V get(K key) {
        K obj = null;
        for(Entry e : entries) {
            obj = (K) e.getKey();
        }
        return obj;

    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public V remove(K key) {
        return null;
    }

    @Override
    public void clear() {

    }

    //хранение ключей - значений
    @Override
    public Set503gen<Entry<K, V>> entrySet() {
        return entrySet();
    }

    //хранение ключей
    @Override
    public Set503gen<K> keySet() {
        return keySet();
    }

    //хранение значений
    @Override
    public List503<V> getValue() {
        return getValue();
    }
}
