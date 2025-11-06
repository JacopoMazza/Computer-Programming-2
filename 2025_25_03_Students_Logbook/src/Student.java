import java.time.LocalDate;

public class Student {

    private String name;
    private String surname;
    private int id;
    private Career myCareer;

    public Student(String name, String surname, int id) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.myCareer = new Career();
    }

    public Student(String name, String surname, int id, Career career) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.myCareer = career;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Career getMyCareer() {
        return myCareer;
    }

    public void setMyCareer(Career myCareer) {
        this.myCareer = myCareer;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", id=" + id +
                ", myCareer=" + myCareer +
                '}';
    }

    public static void main(String[] args) {
        Exam e1 = new Exam();
        Exam e2 = new Exam(27, "CP2", LocalDate.now());
        Exam e3 = new Exam(27, "CP2", LocalDate.now());
        Exam e4 = new Exam(27, "CP2", LocalDate.now());

        Career myCareer = new Career();
        myCareer.insertExam(e1);
        myCareer.insertExam(e2);
        //myCareer.insertExam(e3);
        myCareer.insertExam(e4);

        Student st1 = new Student("Jacopo", "Mazza", 1, myCareer);
        System.out.println(st1);
    }
}
