package cr;//Телефон клиента; имя клиента; номер автомобиля; телефон водителя; имя водителя;
// адрес отправления; адрес назначения; время отправления; время прибытия

public class Travel {
   private String phoneClient;
   private String nameClient;
   private String gosnomer;
   private String phoneDriver;
   private String nameDriver;
   private String addressFrom;
   private String addressTo;
   private TripDate departureDate;
   private TripDate arrivalDate;

   public Travel () {}

    public Travel(String phoneClient, String nameClient, String gosnomer, String phoneDriver, String nameDriver, String addressFrom, String addressTo, TripDate departureDate, TripDate arrivalDate) {
        this.phoneClient = phoneClient;
        this.nameClient = nameClient;
        this.gosnomer = gosnomer;
        this.phoneDriver = phoneDriver;
        this.nameDriver = nameDriver;
        this.addressFrom = addressFrom;
        this.addressTo = addressTo;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
    }

    @Override
    public String toString() {
        return "cr.Travel{" +
                "phoneClient='" + phoneClient + '\'' +
                ", nameClient='" + nameClient + '\'' +
                ", gosnomer='" + gosnomer + '\'' +
                ", phoneDriver='" + phoneDriver + '\'' +
                ", nameDriver='" + nameDriver + '\'' +
                ", addressFrom='" + addressFrom + '\'' +
                ", addressTo='" + addressTo + '\'' +
                ", departureDate=" + departureDate +
                ", arrivalDate=" + arrivalDate +
                '}';
    }

    public String getPhoneClient() {
        return phoneClient;
    }

    public void setPhoneClient(String phoneClient) {
        this.phoneClient = phoneClient;
    }

    public String getNameClient() {
        return nameClient;
    }

    public void setNameClient(String nameClient) {
        this.nameClient = nameClient;
    }

    public String getGosnomer() {
        return gosnomer;
    }

    public void setGosnomer(String gosnomer) {
        this.gosnomer = gosnomer;
    }

    public String getPhoneDriver() {
        return phoneDriver;
    }

    public void setPhoneDriver(String phoneDriver) {
        this.phoneDriver = phoneDriver;
    }

    public String getNameDriver() {
        return nameDriver;
    }

    public void setNameDriver(String nameDriver) {
        this.nameDriver = nameDriver;
    }

    public String getAddressFrom() {
        return addressFrom;
    }

    public void setAddressFrom(String addressFrom) {
        this.addressFrom = addressFrom;
    }

    public String getAddressTo() {
        return addressTo;
    }

    public void setAddressTo(String addressTo) {
        this.addressTo = addressTo;
    }

    public TripDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(TripDate departureDate) {
        this.departureDate = departureDate;
    }

    public TripDate getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(TripDate arrivalDate) {
        this.arrivalDate = arrivalDate;
    }
}
