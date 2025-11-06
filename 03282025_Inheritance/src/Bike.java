public class Bike {

    protected String manufacturer;
    protected BikeType type;
    protected double dailyRate;


    public Bike(){
        this.dailyRate = 0.0;
        this.type = BikeType.RACE;
        this.manufacturer = "NA";
    }

    public Bike(BikeType t){
        this.manufacturer = "NA";
        this.type = t;
        this.dailyRate = calcRate(t);
    }

    public Bike(String m, BikeType t){
        this.manufacturer = m;
        this.type = t;
        this.dailyRate = calcRate(t);

    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public BikeType getType() {
        return type;
    }

    public void setType(BikeType type) {
        this.type = type;
    }

    protected double calcRate(BikeType t){
        return switch (t) {
            case MTB -> 20.0;
            case CITY -> 15.0;
            case RACE -> 35.0;
            case null -> 0.0;
        };
    }

    @Override
    public String toString() {
        return String.format("Bike: %20s - DailyRate: %5.1f [EURO/DAY] - Type: %6s", this.manufacturer, this.dailyRate, this.type);
    }

    public static void main(String[] args) {

        Bike b1 = new Bike();
        Bike b2 = new Bike(BikeType.RACE);
        Bike b3 = new Bike("Graziella", BikeType.CITY);

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);


    }
}


