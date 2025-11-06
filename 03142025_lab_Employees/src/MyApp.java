public class MyApp {
    public static void main(String[] args) {
        Employee[] employeesList = new Employee[3];

        employeesList[0] = new Employee("Jacopo", "Mazza", 3500, 40);
        employeesList[1] = new Employee("Mario", "Rossi", -34.89, 25);
        employeesList[2] = new Employee("Luca", "Bianchi", 100, -7);

        System.out.println("Employees:");
        for(Employee employee : employeesList){
            System.out.println(employee);
        }

        employeesList[0].salaryIncrement(35);
        employeesList[2].salaryIncrementPerc(20);

        System.out.println("Employees After Increment:");
        for(Employee employee : employeesList){
            System.out.println(employee);
        }

        System.out.println("Is employee name Luca?");
        for(Employee employee : employeesList){
            System.out.println(employee.getName() == "Luca");
        }
    }
}
