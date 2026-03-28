package ru.itis.inf503.lab2_4.fi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class FruitMain {
    public static void main(String[] args) {
        List<Fruit> fruits = new ArrayList<>();
        fruits.addAll(List.of(
                new Fruit("Apple", 120),
                new Fruit("Grape", 120),
                new Fruit("Banana", 160),
                new Fruit("Orange", 140),
                new Fruit("Grusha", 180)
        ));

//        fruits.sort(new FruitComparator());
//        fruits.forEach(new FruitPrinter());

        fruits.sort(new Comparator<Fruit>() {
            public int compare(Fruit o1, Fruit o2) {
                return o1.getPrice()-o2.getPrice();
            }
        });
        fruits.forEach(new Consumer<Fruit>() {
            @Override
            public void accept(Fruit fruit) {
                System.out.println(fruit.getName() + " : " + fruit.getPrice());
            }
        });

    }
}
