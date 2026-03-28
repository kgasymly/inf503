package cr;

public class TripDate implements Comparable{
    int yyyy;
    int mon;
    int dd;
    int hh;
    int min;

    public TripDate(int yyyy, int mon, int dd, int hh, int min) {
        this.yyyy = yyyy;
        this.mon = mon;
        this.dd = dd;
        this.hh = hh;
        this.min = min;
    }

    @Override
    public String toString() {
        return "cr.TripDate{" +
                yyyy +
                ":" + mon +
                ":" + dd +
                " " +
                ":" + hh +
                ":" + min +
                '}';
    }


    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
