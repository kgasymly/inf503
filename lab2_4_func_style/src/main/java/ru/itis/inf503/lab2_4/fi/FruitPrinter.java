package ru.itis.inf503.lab2_4.fi;

import java.util.function.Consumer;

public class FruitPrinter implements Consumer<Fruit> {

    @Override
    public void accept(Fruit o) {
        System.out.println(o.getName() + " : " + o.getPrice());
    }
}
