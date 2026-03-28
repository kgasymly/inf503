package ru.itis.inf503.lab2_4.lambda;

import ru.itis.inf503.lab2_4.set.Set503gen;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public class Person {
        public String name;
        public int height;
    }

    public static void main(String[] args) {
        Predicate<String> task1 = s -> s.startsWith("Муз");

        Function<Integer, String> task2 = n -> String.valueOf(n);

        Comparator<Person> task3 = (o1, o2) -> o1.height - o2.height;

        Consumer<Person> task4 = x -> System.out.println(x.name);

        List<Integer> task5 = new ArrayList<>(List.of(1,5,7,6,9));
        task5.sort((o1,o2) -> o2 - o1);

        task5.replaceAll(n -> n%16);
        System.out.println(task5);




    }
}
