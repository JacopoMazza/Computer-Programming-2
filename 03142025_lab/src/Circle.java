public class Circle {

    private double radius;



    private double center_x;
    private double center_y;
    private String circle_id;

    /*primary constructor*/
    public Circle(final  double radius, final double center_x, final double center_y, final String circle_id){
        this.radius = radius;
        this.circle_id = circle_id;
        this.center_x = center_x;
        this.center_y = center_y;
    }


    public Circle(double radius, double center_x, double center_y) {
       this(radius, center_x, center_y, "");
    }



    public double getCenter_x() {
        return center_x;
    }

    public double getCenter_y() {
        return center_y;
    }

    public double getRadius() {
        return radius;
    }

    public String getCircle_id() {
        return circle_id;
    }

    public void setCenter_x(double center_x) {
        this.center_x = center_x;
    }

    public void setCircle_id(String circle_id) {
        this.circle_id = circle_id;
    }

    public void setCenter_y(double center_y) {
        this.center_y = center_y;
    }


    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea(){
        return Math.pow(this.radius, 2) * Math.PI;
    }

    public double getPerimeter(){
        return 2*this.radius * Math.PI;
    }

    private double centerDistance(Circle c2){
        double dist = Math.sqrt(
                Math.pow((this.center_x - c2.getCenter_x()), 2) + Math.pow((this.center_y - c2.getCenter_y()),2)
        );

        return dist;
    }

    public boolean isIntersecting(Circle c2){
        return centerDistance(c2) < this.radius + c2.getRadius();
    }


    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                ", center_x=" + center_x +
                ", center_y=" + center_y +
                ", circle_id='" + circle_id + '\'' +
                '}';
    }

    public static void main(String[] args) {

    }
}

