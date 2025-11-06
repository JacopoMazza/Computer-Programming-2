public class Person {

    int age;
    String name;

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }


    public Person(int age, String name){
        this.age = age;
        this.name = name;
    }

    public void print(){
        System.out.println("Person Info");
        System.out.println("name: " + this.name);
        System.out.println("age: " + this.age);
    }

    public static void main(String[] args) {

        Person p1 = new Person(22, "Jacopo");
        p1.print();
    }
}
