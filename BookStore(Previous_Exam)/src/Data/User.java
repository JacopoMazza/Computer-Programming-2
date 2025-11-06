package Data;

public class User implements Comparable<User>{

    private String name;
    private String surname;
    private int id;

    public User(String name, String surname, int id) {
        this.name = name;
        this.surname = surname;
        this.id = id;
    }

    public User() {
        this.name = "NA";
        this.surname = "NA";
        this.id = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int Id) {
        this.id = Id;
    }

    public int getId() {
        return this.id;
    }


    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return String.format("User: %5d, %10s %15s ", this.id, this.surname, this.name);
    }

    public static void main(String[] args) {
        User u1 = new User("Jacopo", "Mazza", 186);
        User u2 = new User("Ele", "Alabiso", 186);
        User u3 = new User();
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u1.equals(u3));
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        else if (this.getClass() != obj.getClass()) return false;
        else {
            return this.id == ((User) obj).getId();
        }
    }

    @Override
    public int compareTo(User o) {
        int ret = this.surname.compareToIgnoreCase(o.getSurname());
        if(ret != 0) return ret;
        return this.name.compareToIgnoreCase(o.getSurname());
    }
}
