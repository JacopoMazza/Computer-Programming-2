/**
 * Class representing an employee
 * extends class Person
 */
public class Employee extends Person{


    private double monthlySalary;

    public Employee(String firstName, String lastName, double monthlySalary, int age) {
        super(firstName, lastName, age);

        if(monthlySalary <= 0.0){
            this.monthlySalary = 0.0;
        }else this.monthlySalary = monthlySalary;



    }


    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    @Override
    public String toString() {

        return super.toString() +
                ", monthlySalary=" + monthlySalary ;
    }

    public void salaryIncrement(double increment){
        this.monthlySalary += increment;
    }

    public void salaryIncrementPerc(double percIncrement){
        double increment = this.monthlySalary * (percIncrement / 100);
        this.salaryIncrement(increment);
    }


}
