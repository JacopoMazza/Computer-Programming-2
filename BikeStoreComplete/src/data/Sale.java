package data;

import java.time.LocalDateTime;

public class Sale {
    static int id0 = 1; // Initial ID

    int id; // Sale Id
    int nb; // Number of items
    Bike bike;
    double total; // Total amount
    LocalDateTime ldt; //Date of sell

    public Sale() {
        this.id = 0;
        this.nb = 0;
        bike = null;
        total = 0;
        ldt = LocalDateTime.now();
    }

    public Sale(int n, Bike b){
        this.id = id0++;
        nb = n;
        bike = b;
        total = n*b.getCost();
        ldt = LocalDateTime.now();

    }

    /***
     *
     *
     * @param n --> number of items sold
     * @param c --> cost of individual bike (discounted by days)
     * @param b --> bike object sold
     */
    public Sale(int n,double c,  Bike b){
        this.id = id0++;
        nb = n;
        bike = b;
        total = this.nb * c;
        ldt = LocalDateTime.now();

    }

    @Override
    public String toString() {
        return String.format("Sale %4d: %150s, quantity: %6d, total: %.3f, date of sale: %20s",id0, bike,nb,total,ldt);
    }

    public static int getId0() {
        return id0;
    }

    public static void setId0(int id0) {
        Sale.id0 = id0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNb() {
        return nb;
    }

    public void setNb(int nb) {
        this.nb = nb;
    }

    public Bike getBike() {
        return bike;
    }

    public void setBike(Bike bike) {
        this.bike = bike;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDateTime getLdt() {
        return ldt;
    }

    public void setLdt(LocalDateTime ldt) {
        this.ldt = ldt;
    }


}


