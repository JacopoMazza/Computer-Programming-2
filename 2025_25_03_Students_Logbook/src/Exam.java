import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * mark of the exam
 * name of the course
 * date
 */
public class Exam {

    private int mark;
    private String course;
    private LocalDate date;

    /**
     * Constructors
     */
    public Exam(){
        this.mark = 0;
        this.course = "NA";
        this.date = LocalDate.of(1970, 01,01);
    }

    public Exam(int mark, String course, LocalDate date) {
        this.mark = mark;
        this.course = course;
        this.date = date;
    }

    public Exam(String name, int mark, int y, int m, int d){
        this.mark = mark;
        this.course = name;
        this.date = LocalDate.of(y,m,d);
    }

    public Exam(String name, int mark, String strDate){

        this.mark = mark;
        this.course = name;

        try{
            DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            this.date = LocalDate.parse(strDate, format);
        } catch (Exception e) {
            this.date = LocalDate.EPOCH;
        }


    }

    /**
     *
     * getters and setters
     */
    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Exam{" +
                "mark=" + mark +
                ", course='" + course + '\'' +
                ", date=" + date +
                '}';
    }

    public static void main(String[] args) {

        Exam myExam = new Exam();
        Exam ex2 = new Exam(30, "CP2", LocalDate.now());
        Exam ex3 = new Exam("Probability", 24, 2025, 6, 23);
        Exam ex4 = new Exam("CP2", 23, "2025.05003");

        System.out.println(myExam);
        System.out.println(ex2);
        System.out.println(ex3);
        System.out.println(ex4);
    }
}
