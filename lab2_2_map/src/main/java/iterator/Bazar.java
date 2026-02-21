package iterator;

import java.util.Iterator;

public class Bazar implements Iterator<Fruit>, Iterable<Fruit> {
    private Fruit[] fruits = new Fruit[5];

    private int current = 0;

    public Bazar(String[] names) {
        for(int i = 0; i<names.length;++i) {
            fruits[i] = new Fruit(names[i]);
        }
    }

    @Override
    public boolean hasNext() {
        return current < fruits.length;
    }

    @Override
    public Fruit next() {
        return fruits[current++];
    }

    public static void main(String[] args) {
        Bazar bazar = new Bazar(new String[]{"Яблоко","Груша","Апельсин","Лимон","Гранат"});

//        while (bazar.hasNext()) {
//            System.out.println(bazar.next());
//        }
        for(Fruit f : bazar) {
            System.out.println(f);
        }
    }

    @Override
    public Iterator<Fruit> iterator() {
        return this;
    }
}
