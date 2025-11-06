public class Client {

    private String fullName;
    private String phoneNumber;
    private String id;
    private double discPerc;

    public Client(){
        this.fullName = "NA";
        this.phoneNumber = "NA";
        this.id = "NA";
        this.discPerc = 0.0;
    }


    public Client(String fullName, String phoneNumber, double discPerc, String id) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.discPerc = discPerc;
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getDiscPerc() {
        return discPerc;
    }

    public void setDiscPerc(double discPerc) {
        this.discPerc = discPerc;
    }

    @Override
    public String toString() {
        return String.format("Client %10s - Name: %20s - Phone Number: %10s - Discount Percentage: %2.1f", this.id, this.fullName, this.phoneNumber, this.discPerc);
    }

    public static void main(String[] args) {
        Client c1 = new Client("Jacopo Mazza", "3669900645", 10.0, "12acr");
        Client c2 = new Client();

        System.out.println(c1);
        System.out.println(c2);
    }
}
