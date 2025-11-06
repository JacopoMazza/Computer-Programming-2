import java.time.LocalDate;

public class Career {

    private int numExams;
    private float mean;
    private final int MAX_EXAMS = 5;
    private Exam[] examsList = new Exam[MAX_EXAMS];


    /**
     * Constructors
     */
    public Career(){
        numExams = 0;
        mean = 0;
    }



    public int getNumExams() {
        return numExams;
    }

    public void setNumExams(int numExams) {
        this.numExams = numExams;
    }

    public float getMean() {
        return mean;
    }

    public void setMean(float mean) {
        this.mean = mean;
    }

    public Exam[] getExamsList() {
        return examsList;
    }

    public void setExamsList(Exam[] examsList) {
        this.examsList = examsList;
    }

    public void insertExam(Exam e){

        if(numExams < MAX_EXAMS){
            examsList[numExams] = e;
            numExams ++;

        }
    }

    float computeMean(){
        int mean = 0;
        for (int i = 0; i < numExams; i++){
            mean += this.examsList[i].getMark();
        }
        mean = mean / numExams;
        return mean;
    }

    public String toString(){

        String r = "";
        for(int i = 0; i < numExams; i++){
            r = r + examsList[i] + "\n";
        }
        r = r +"mean: " + computeMean();

        return "Career{" + r + "}";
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

        System.out.println(myCareer);
    }
}
