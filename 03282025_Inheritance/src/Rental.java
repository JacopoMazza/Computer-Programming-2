import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Rental {

    private Bike bike;
    private Client customer;
    private LocalDate dateOfRent;

    public Rental(Bike bike, Client customer, LocalDate dateOfRent) {
        this.bike = bike;
        this.customer = customer;
        this.dateOfRent = dateOfRent;
    }


    public Rental(Bike bike, Client customer, String dateOfRent) {
        this.bike = bike;
        this.customer = customer;

        LocalDate parsedDate;
        try {
            parsedDate = LocalDate.parse(dateOfRent);
        }catch (Exception e){
            parsedDate = LocalDate.of(1970,1,1);
        }
        this.dateOfRent = parsedDate;
    }

    public LocalDate getDateOfRent(){
        return this.dateOfRent;
    }
    public long getDaysOfRent(LocalDate returnDate){
        return  ChronoUnit.DAYS.between(this.getDateOfRent(), returnDate);
    }

    public long getDaysOfRent(String returnDate){
        return  ChronoUnit.DAYS.between(this.getDateOfRent(), LocalDate.parse(returnDate));
    }

    public double getRentalCost(LocalDate returnDate){
        long daysOfRent = getDaysOfRent(returnDate);
        double totCost = this.bike.dailyRate * daysOfRent;
        return totCost - (totCost * (this.customer.getDiscPerc() / 100));
    }

    @Override
    public String toString() {

        return String.format("Rental:\nDate of Rent: %s\n%s\n%s",this.dateOfRent, this.bike.toString(), this.customer.toString());
    }

    public static void main(String[] args) {
        Client c1 = new Client("Jacopo Mazza", "3669900645", 10.0, "12acr");

        Bike b3 = new Bike("Graziella", BikeType.CITY);
        Bike b4 = new EBike("SCOTT", BikeType.RACE, 300.0);

        Rental r1 = new Rental(b3, c1, "18/10/2025");
        Rental r2 = new Rental(b4, c1, "2025-02-20");


        System.out.println(r1);
        System.out.println(r1.getDaysOfRent(LocalDate.now()));
        System.out.println(r1.getRentalCost(LocalDate.now()));

        System.out.println(r2);
        System.out.println(r2.getDaysOfRent(LocalDate.now()));
        System.out.println(r2.getRentalCost(LocalDate.now()));
    }
}


