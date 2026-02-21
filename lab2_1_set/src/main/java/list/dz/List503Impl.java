package list.dz;

import java.util.Scanner;

public class List503Impl<T> implements List503{
    private T[] list;
    private int size = 0;

    @Override
    public int size() {
        return list.length+1;
    }

    @Override
    public boolean isEmpty() {
        if(list.length == 0) {
            return false;
        } else {return true;}
    }

    @Override
    public T[] add(Object o) {
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < size+1; i++) {
        Object x = sc.next();
        Object[] d = new Object[size*2];
        d[i] = x;
        d = list;
        return list;
        }
        return null;
    }

    @Override
    public void clear() {
        list = (T[]) new Object[size++];
        size = 0;
    }

    @Override
    public void remove(Object o) {
        for (int i = 0; i < size; i++) {
                if (i == size - 1) {
                    list[i] = null;
                } else {
                    for (int j = i; j < size - 1; j++) {
                        list[j] = list[j + 1];
                    }
                    list[size-1]=null;
                }
                size--;
                return;
        }
    }

    @Override
    public void search() {

    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public void addToPosition(Object o) {

    }
}
