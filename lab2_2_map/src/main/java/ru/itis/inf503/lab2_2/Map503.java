package ru.itis.inf503.lab2_2;


import list.dz.List503;

public interface Map503<K, V> {
    public interface Entry<K,V> {
        K getKey();
        V getValue();
//        Iterator<Entry<K,V>> iterator();
        boolean hasNext();
        Entry<K,V> next();
        void setNext(Entry<K,V> nexti);
    }


    void put(K key, V value);
    V get(K key);
    int size();
    V remove(K key);
    Entry<K, V>[] clear();
    Set503gen<Entry<K,V>> entrySet();
    Set503gen<K> keySet();
    List503<V> getValues();
}
