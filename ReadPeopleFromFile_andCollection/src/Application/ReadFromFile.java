package Application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads objects from file "filename"
 * checks for comments with starting string "commentString"
 * separates fields with "separator" string
 */
public class ReadFromFile {

    private String filename;
    private String commentString;
    private String separator;
    private int fieldsNum;

    public ReadFromFile(String filename, String commentString, String separator, int fieldsNum) {
        this.filename = filename;
        this.commentString = commentString;
        this.separator = separator;
        this.fieldsNum = fieldsNum;
    }

    public ReadFromFile(String filename){
        this.filename = filename;
        this.commentString = "#";
        this.separator = ",";
        this.fieldsNum = 1;
    }

    private String getAbsolutePath(){
        return new File(this.filename).getAbsolutePath();
    }

    /**
     *
     * @param subString  the substring to check
     * @param s the string in which looking for the substring
     * @return true if substring is the starting substring of string false otherwise
     */
    private boolean checkInitialSubstring(String subString, String s){
        boolean ret = true;

        if (subString.length() > s.length()) ret =  false;
        else {
            for (int i = 0; i < subString.length(); i++){
                if (s.charAt(i) != subString.charAt(i)){
                    ret = false;
                    break;
                }
            }
        }

        return ret;

    }

    /**
     *
     * @return an array list of Objects taken by parsing the file
     *
     */
    public ArrayList<Object> parseFile(){
        //list containing objects parsed from file
        ArrayList <Object> retList = new ArrayList<>();

        //object to store each line of the file
        String line = "";

        try{

            //objects to read a file
            File fileToParse = new File(this.getAbsolutePath());
            System.out.println(this.getAbsolutePath());
            FileReader fileReader = new FileReader(fileToParse, StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(fileReader);



            while ((line = bufferedReader.readLine()) != null) {
                //split the line read into tokens with the defined separator


                String[] parsedLineElements = line.split(this.separator); // \\s+ to check multiple spaces

                //check if the line is formatted accordingly
                if(parsedLineElements.length == this.fieldsNum){

                    if (!this.checkInitialSubstring(this.commentString, parsedLineElements[0])){

                        //fills the object with parsed data
                        Person p = new Person(parsedLineElements[0], parsedLineElements[2],parsedLineElements[1],parsedLineElements[4],parsedLineElements[3],parsedLineElements[5]);
                        System.out.println("Adding Person to Array: " + p);
                        retList.add(p);

                    }else System.out.println("Comment Spotted!");



                }else System.out.println("Wrong number of fields in file!");

            }

        } catch (Exception e) {
            System.out.println("Error Occured while parsing file");
            e.printStackTrace();
        }

        return retList;

    }

    public static void main(String[] args) {
        ReadFromFile fread = new ReadFromFile("src/Data/nomi.txt", "#", "\\s+",6);

        ArrayList<Object> list = fread.parseFile();
        System.out.println("List:");
        for(Object p: list){
            System.out.println(p);
        }
    }
}
