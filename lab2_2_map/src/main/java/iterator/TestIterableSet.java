package iterator;

import ru.itis.inf503.lab2_2.Set503GenImpl;

public class TestIterableSet {
    public static void main(String[] args) {
        Set503GenImpl<Fruit> set = new Set503GenImpl<>();

        set.add(new Fruit("Apple 1"));
        set.add(new Fruit("Apple 2"));
        set.add(new Fruit("Apple 3"));

        for(Fruit f : set) {
            System.out.println(f);
        }
    }
}
