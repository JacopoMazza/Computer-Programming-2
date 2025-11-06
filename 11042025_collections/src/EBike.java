public class EBike extends Bike {

    private double kmPerCharge;

    public EBike(BikeType t){
        super(t);
        this.kmPerCharge = 0.0;
    }

    public EBike(){
        super();
        this.kmPerCharge = 0;
    }

    public EBike(String m, BikeType t, Double km){
        super(m,t);
        this.kmPerCharge = km;
    }

    public double getKmPerCharge() {
        return kmPerCharge;
    }

    public void setKmPerCharge(double kmPerCharge) {
        this.kmPerCharge = kmPerCharge;
    }

    @Override
    public String toString() {
        return String.format("EBike: %20s - DailyRate: %5.1f [EURO/DAY] - Type: %6s - KmPerCharge: %5.1f", this.manufacturer, this.dailyRate, this.type, this.kmPerCharge);

    }

    public static void main(String[] args) {
        EBike eb1 = new EBike();
        EBike eb2 = new EBike(BikeType.MTB);
        EBike eb3 = new EBike("Fiat", BikeType.CITY, 230.0);

        System.out.println(eb1);
        System.out.println(eb2);
        System.out.println(eb3);
    }
}
