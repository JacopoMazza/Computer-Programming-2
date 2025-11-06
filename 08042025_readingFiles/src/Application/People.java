package Application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class People {

    private String name;
    private  String surname;
    private String gender;
    private String city;
    private String socSecNo;
    private LocalDate dateOfBirth;

    public People(){
        this.name = "NA";
        this.surname = "NA";
        this.dateOfBirth = LocalDate.now();
    }

    public People(String name, String surname, String gender, String city, String socSecNo, LocalDate dateOfBirth) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.city = city;
        this.socSecNo = socSecNo;
        this.dateOfBirth = dateOfBirth;
    }

    public People(String name, String surname, String gender, String city, String socSecNo, String dateOfbirth) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.city = city;
        this.socSecNo = socSecNo;

        LocalDate parsedDate;
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("d/M/yyyy");
        try {
            parsedDate = LocalDate.parse(dateOfbirth, format);
            this.dateOfBirth = parsedDate;

        }catch (DateTimeParseException e){
            this.dateOfBirth = LocalDate.now();
        }


    }

    @Override
    public String toString() {
        String ret;
        ret = String.format("%10s %10s %2s %10s %15s %15s", this.name, this.surname, this.gender, this.dateOfBirth, this.city, this.socSecNo);
        return ret;
    }

    public static void main(String[] args) {

    }
}
