package data;


import java.time.LocalDate;

public class EBike extends Bike  {
    protected double batterySize;

    public double getBatterySize() {
        return batterySize;
    }

    public void setBatterySize(double batterySize) {
        this.batterySize = batterySize;
    }
    public EBike(){
        super();
        this.batterySize=0;
    }
    public EBike(int id, String m, String model, double ws, double c, bikeType t, double b, LocalDate ld){
        super(id,m,model,ws,c,bikeType.UNKNOWN,ld);
        this.setType(t);
        this.setBatterySize(b);
    }
    public String toString(){
        return String.format("EBike id %d: Date %12s %15s Model %10s Type: %10s Cost: %7.2f WheelSize: %4.1f Battery: %4.0f",
                this.id, this.getDateIn(),
                this.manufacturer, this.getModel(),this.type.toString(), this.cost,this.wheelSize,
                this.batterySize);
    }
//    public EBike cloneBike(){
//        EBike eb01 = new EBike(this.getId(),this.getManufacturer(),this.getModel(),
//                this.getWheelSize(),this.getCost(),this.getType(),this.getBatterySize());
//        System.out.println("ClonataEBike");
//        return eb01;
//    }

    public static void main(String[] argv){
        LocalDate ld = LocalDate.now();

        Bike b10 = new Bike(121,"Campagnolo","goldfinger",26,9500,bikeType.ROAD,ld);
        EBike b11 = new EBike(231,"FOCUS","wind",29,12500,bikeType.EBIKE,600,ld);
//        Bike b12 = b10.cloneBike();
//        EBike b14 = b11.cloneBike();

        Bike [] catalog = {
                new Bike(),
                new Bike(101,"Pinarello","scorpiom",28,4500,bikeType.ROAD,ld),
                new Bike(131,"Coppi","dragon",29,6500,bikeType.MTB,ld),
                new Bike(141,"Campagnolo","Marilu",26,500,bikeType.CITYBIKE,ld),
                b10,
                b11,

//                b12,
//                b14,


        };

        for (Bike b:catalog){
            System.out.println(b);
        }
    }

}
