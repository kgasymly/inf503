package ru.itis.inf503.lab2_4.booking;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class MainBooking {
    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        BookingsData data = mapper.readValue(
                new File("bookings.json"), BookingsData.class);

        //data.getBookings().forEach(b -> System.out.println(b));

        long countF = data.getBookings().stream()
                .filter(b -> b.getHotel().getId() == 150)
                .filter(p -> p.getPerson().getGender().equals("Female"))
                .count();

        long countM = data.getBookings().stream()
                .filter(b -> b.getHotel().getId() == 150)
                .filter(p -> p.getPerson().getGender().equals("Male"))
                .count();

        System.out.println(countM+"/"+countF);

        //2. Вывести список населенных пунктов в отсортированном виде, из которых прибыли гости
        data.getBookings().stream()
                .map(b -> b.getPerson().getFromcity())
                .distinct()
                .sorted((a,b) -> a.compareTo(b))
                .forEach(s -> System.out.println(s));

        //3
        data.getBookings().stream()
                .collect(Collectors.toMap(b -> b.getHotel().getName(),
                        b -> 1, (v1,v2) -> v1+v2))
                .forEach((k,v) -> System.out.println(k+" "+v));

        //4
    }
}
