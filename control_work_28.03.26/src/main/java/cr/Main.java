package cr;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException{
        File file = new File("variant2.csv");

        ObjectMapper mapper = new ObjectMapper();

        JavaType listType = typeFactory.constructCollectionType(new File("variant2.csv"), TravelData.class)
        TravelData data1 = mapper.readValue(
                new File("variant2.csv"), TravelData.class);

        long k = data1.getTravels().stream()
                        .map(b -> b.getGosnomer())
                                .count();

        data1.getTravels().stream()
                .collect(Collectors.toMap(b -> b.getGosnomer(),b1 -> k))
                .forEach((key,v) -> System.out.println(key+" "+v));


        // вывести все поездки в порядке возрастания времени начала поездки
        data1.getTravels().stream()
                .sorted((o1, o2) -> o1.getDepartureDate()-o2.getDepartureDate())
                .collect(Collectors.toList());

        //подсчитать количество разных клиентов такси
        long counter = data1.getTravels().stream()
                .map(b -> b.getPhoneClient())
                .distinct()
                .count();


        //Прочитать текст из файла,  подсчитать количество разных клиентов такси (по определенному адресу)
        long kk = data1.getTravels().stream()
                .map(b -> b.getPhoneClient())
                .distinct()
                .count();


        // Прочитать текст из файла,  найти количество разных адресов в базе данных
        long g = data1.getTravels().stream()
                .map(b -> b.getAddressFrom())
                .distinct()
                .count();
        long g1 = data1.getTravels().stream()
                .map(b -> b.getAddressTo())
                .distinct()
                .count();
        long gg = g + g1;


        //Прочитать текст из файла,  найти количество разных автомобилей
        long avtos = data1.getTravels().stream()
                .map(b->b.getGosnomer())
                .distinct()
                .count();

        //. Прочитать текст из файла,  найти количество разных водителей
        long drivers = data1.getTravels().stream()
                .map(b->b.getNameDriver())
                .distinct()
                .count();
    }
}
