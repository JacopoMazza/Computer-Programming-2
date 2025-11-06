import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        Bike bk01 = new Bike("Scott Performance", BikeType.MTB);
        EBike bk02 = new EBike("FOCUS", BikeType.CITY, 250.0);
        Bike bk03 = new EBike("Scott SuperElectr", BikeType.RACE, 150.0);

        System.out.println(bk01);
        System.out.println(bk02);
        System.out.println(bk03);

        List<Bike> catalog = new ArrayList<>();
        catalog.add(bk01);
        catalog.add(bk02);
        catalog.add(bk03);

        System.out.println(catalog);
        //applying sorting with compare to specified in class Bike
        Collections.sort(catalog);
        System.out.println(catalog);

        Collections.sort(catalog, Bike::compareTo);
        System.out.println(catalog);
    }
}
