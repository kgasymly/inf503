package ru.itis.inf503.lab2_3;

import java.util.*;

public class PrintService {

    class CompareByNumber implements Comparator<Transport> {

        @Override
        public int compare(Transport o1, Transport o2) {
            return o1.getNumber().compareTo(o2.getNumber());
        }
    }

    public void printSortedByteNumber(List<Transport> transports) {
        transports.sort(new CompareByNumber());
        for(Transport o : transports) {
            System.out.println(o.getNumber() + o.getWorkTimeBegin());
        }
    }

    public void printSortedByteRouteNumber(List<Transport> transports) {
        transports.sort(new Comparator<Transport>() {
            public int compare(Transport o1, Transport o2) {
                return o1.getRouteNumber().compareTo(o2.getRouteNumber());
            }
        });
        for(Transport o : transports) {
            System.out.println(o.getRouteNumber() + " - " + o.getWorkTimeBegin() + o.getWorkTimeEnd());
        }
    }


    public void printCountRouteNumbers(List<Transport> transports) {
    Set<String> razniy = new HashSet<>();
        for (Transport t : transports) {
            razniy.add(t.getRouteNumber());
        }
        System.out.println(razniy.size());
    }

    public void printCountTS(List<Transport> transports) {

    }


}


