package ru.itis.inf503.lab2_2;

import list.dz.List503;

import java.util.Iterator;
import java.util.Objects;

public class Map503Impl<K, V> implements Map503<K, V>, Iterator<Map503.Entry<K,V>> {

    @Override
    public boolean hasNext() {
        return size < entries.length;
    }

    @Override
    public Entry<K, V> next() {
        return (Entry<K,V>)entries[current++];
    }


    class EntryImpl<K,V> implements Entry<K,V> {
        public K key;
        public V value;
        Entry<K,V> nexti;


        public K getKey(){
            return key;
        };


        public V getValue(){
            return value;
        }

        public void setValue(V value) {
            this.value = value;
        }

        @Override
        public boolean hasNext() {
            return size < entries.length;
        }

        @Override
        public EntryImpl<K, V> next() {
            return (EntryImpl<K,V>)entries[current++];
        }

        public void setNext(Entry<K, V> nexti) {
            this.nexti = nexti;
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


    private EntryImpl<K, V>[] entries = new EntryImpl[10];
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
            entries[index].setValue(value);
        } else {
            if (size == entries.length) {
                EntryImpl<K, V> temp[] = new EntryImpl[entries.length * 2];
                System.arraycopy(entries, 0, temp, 0, size);
                entries = temp;
            }
            entries[size++] = new EntryImpl<>(key, value);
        }
//        throw new NullPointerException();
    }

    @Override
    public V get(K key) {
        if(key == null) return null;
        int index = Math.abs(key.hashCode() % entries.length);
        EntryImpl<K, V> curr = entries[index];
        while (curr != null) {
            if(curr.getKey().equals(key)){
                V value = curr.getValue();
                return value;
            }
            curr = curr.next();
        }
        return null;
    }

    @Override
    public int size() {
        return entries.length;
    }

    @Override
    public V remove(K key) {
        if(key == null) return null;
        int index = Math.abs(key.hashCode() % entries.length);
        EntryImpl<K, V> curr = entries[index];
        EntryImpl<K, V> prev = null;
        while (curr != null) {
            if(curr.getKey().equals(key)){
                V value = curr.getValue();
                if(prev == null) {
                    entries[index] = curr.next();
                } else{
                    prev.setNext(curr.next());
                }
                return value;
            }
            prev = curr;
            curr = curr.next();
        }
        return null;
    }

    @Override
    public Entry<K, V>[] clear() {
        entries = new EntryImpl[entries.length];
        return entries;

    }

    //хранение ключей - значений
    @Override
    public Set503gen<Entry<K, V>> entrySet() {
        Set503GenImpl<Entry<K, V>> sets = new Set503GenImpl<>();
        for(int i = 0; i < entries.length; i++) {
            if(entries[i] != null) {
                sets.add(entries[i]);
            }
        }
        return sets;
    }

    //хранение ключей
    @Override
    public Set503gen<K> keySet() {
        Set503GenImpl<K> setKeys = new Set503GenImpl<>();
        for(int i = 0; i < entries.length; i++) {
            if(entries[i].getKey() != null) {
                K key = entries[i].getKey();
                if(key != null) {
                setKeys.add(entries[i].getKey());
            };
        }
    }
        return setKeys;
    }

    //хранение значений
    @Override
    public List503<V> getValues() {
        List503Impl<V> listValues = new List503Impl<>();
        for(int i = 0; i < entries.length; i++) {
            if(entries[i].getValue() != null) {
                V values = entries[i].getValue();
                if(values != null) {
                    listValues.add(entries[i].getValue());
                };
            }
        }
        return (List503<V>) listValues;
    }
}