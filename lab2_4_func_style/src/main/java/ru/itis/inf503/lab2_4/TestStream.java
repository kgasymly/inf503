package ru.itis.inf503.lab2_4;

import java.util.ArrayList;
import java.util.List;

public class TestStream {
    public static void main(String[] args) {
        List<String> task1 = new ArrayList<>(List.of(
                "Владимир","Суздаль", "Владивосток"));
        Double result1 = task1.stream()
                .filter(s -> s.startsWith("Вл"))
                .map(s -> s.length())
                .mapToInt(a -> a)
                .average().getAsDouble();
        System.out.println(result1);

        List<String> task3 = new ArrayList<>(List.of("Арбуз", "Яблоко", "Помидор", "Собака"));
        task3.stream()
                .filter(s->s.length() ==5 )
                .sorted((a,b)-> a.compareTo(b))
                .toList().forEach(s -> System.out.println(s));
    }

}
