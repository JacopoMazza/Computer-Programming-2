package model;



import data.Bike;
import data.Sale;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Sales {
    List<Sale> mySales;
    public Sales(){
        mySales = new ArrayList<>();
    }

    public String sellById(int id,int n,ReadFile cat){
        Bike b = new Bike();
        if (cat == null){
            return ("You need to load the price list first");
        }
        b = cat.findElement(id);

        if (b != null){

            //Compute discount based on dates

            double days = ChronoUnit.DAYS.between(b.getDateIn(), LocalDate.now());
            double total = b.getCost() * (1 - days/100.0);

            Sale ms = new Sale(n,total, b);
            mySales.add(ms);
            return ms.toString();

        } else {
            return "Your ID is not present";
        }

    }


    public void sortTotalDesc(){
        Collections.sort(mySales, new Comparator<Sale>() {
            //Sort based on ascending order of dataLimit
            @Override
            public int compare(Sale obj1, Sale obj2) {

                int c = - (int) (obj1.getTotal()-obj2.getTotal());
                return c;

            }
        });
    }

    @Override
    public String toString() {
        String s="";
        for ( Sale b: mySales){
            s += b+"\n";
        }
        return s;
    }
}
