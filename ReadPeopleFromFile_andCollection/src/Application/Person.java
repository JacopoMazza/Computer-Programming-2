package Application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Person {

    private String name;
    private String surname;
    private Gender gender;
    private String cityOfBirth;
    private LocalDate dateOfBirth;
    private String ssn;

    public Person(String name, Gender gender, String surname, String cityOfBirth, LocalDate dateOfBirth, String ssn) {
        this.name = name;
        this.gender = gender;
        this.surname = surname;
        this.cityOfBirth = cityOfBirth;
        this.dateOfBirth = dateOfBirth;
        this.ssn = ssn;
    }

    public Person(){
        this.name = "NA";
        this.surname = "NA";
        this.gender = Gender.O;
        this.cityOfBirth = "NA";
        this.ssn = "NA";
        this.dateOfBirth = LocalDate.now();
    }


    public Person(String name, Gender gender, String surname, String cityOfBirth, String dateOfBirth, String ssn) {
        this.name = name;
        this.gender = gender;
        this.surname = surname;
        this.cityOfBirth = cityOfBirth;
        this.ssn = ssn;

        //formatted string date
        DateTimeFormatter format = DateTimeFormatter.ofPattern("d/M/yyyy");
        try {
            this.dateOfBirth = LocalDate.parse(dateOfBirth,format);
        } catch (Exception e) {
            this.dateOfBirth = LocalDate.now();
            System.out.println("Default Date Initialized");
        }
    }

    public Person(String name, String gender, String surname, String cityOfBirth, String dateOfBirth, String ssn) {
        this.name = name;
        this.gender = this.stringToGender(gender);
        this.surname = surname;
        this.cityOfBirth = cityOfBirth;
        this.ssn = ssn;

        //formatted string date
        DateTimeFormatter format = DateTimeFormatter.ofPattern("d/M/yyyy");
        try {
            this.dateOfBirth = LocalDate.parse(dateOfBirth,format);
        } catch (Exception e) {
            this.dateOfBirth = LocalDate.now();
            System.out.println("Default Date Initialized");
        }
    }

    private Gender stringToGender(String s){
        return switch (s.toUpperCase()){
            case "M" -> Gender.M;
            case "F" -> Gender.F;
            default -> Gender.O;
        };
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCityOfBirth() {
        return cityOfBirth;
    }

    public void setCityOfBirth(String cityOfBirth) {
        this.cityOfBirth = cityOfBirth;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    @Override
    public String toString() {

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = this.dateOfBirth.format(format);

        return String.format("Name: %15s - Surname: %15s - Gender: %2s - City of Birth: %20s - Date of Birth: %8s - SSN: %20s"
                , this.name,
                this.surname,
                this.gender,
                this.cityOfBirth,
                formattedDate,
                this.ssn
        );

        //return String.format("Name %15s", this.name);
    }

    public static void main(String[] args) {
        Person p01,p02,p03;
        p01 = new Person();
        p02 = new Person("Jacopo", Gender.M, "Mazza", "Modena", "5/3/2003", "MZZJPN03C05F257P" );
        p03 = new Person("Eleonora", Gender.F, "Alabiso", "Milano", LocalDate.of(2002, 3, 8), "ELEALABISO2");
        Person p04 = new Person("SomeName", Gender.O, "SomeSurname", "City", "05-03-2003", "someSSN");

        System.out.println(p01);
        System.out.println(p02);
        System.out.println(p03);
        System.out.println(p04);

    }
}
