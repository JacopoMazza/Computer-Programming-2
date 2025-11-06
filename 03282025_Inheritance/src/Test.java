public class Test {

    public static void main(String[] args) {

        Bike bk01 = new Bike("Scott Performance", BikeType.MTB);
        EBike bk02 = new EBike("FOCUS", BikeType.CITY, 250.0);
        Bike bk03 = new EBike("Scott SuperElectr", BikeType.RACE, 150.0);

        System.out.println(bk01);
        System.out.println(bk02);
        System.out.println(bk03);
    }
}
