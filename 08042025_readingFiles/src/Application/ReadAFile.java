package Application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ReadAFile {

    public ReadAFile(String filename){
        //get absolute path of file
        String path = new File(filename).getAbsolutePath();
        System.out.println(path);

        String line = null;
        BufferedReader bufferedReader = null;
        try {

            //create objects to read from file
            File csvFile = new File(path);
            FileReader fileReader = new FileReader(csvFile, StandardCharsets.UTF_8);
            bufferedReader = new BufferedReader(fileReader);

            //read one line until the file is empty
            while ((line = bufferedReader.readLine()) != null) {
            //split the line read into tokens with the defined separator
                String[] csvLineElements = line.split("\\s+"); // \\s+ to check multiple spaces

                //check if the line is formatted accordingly
                if(csvLineElements.length == 6){

                    People p = new People(csvLineElements[0], csvLineElements[1],csvLineElements[2],csvLineElements[4], csvLineElements[5],csvLineElements[3]);
                    System.out.println(p);
                }

            }
        }
        catch (IOException e) {
            System.out.println("Error Occured while parsing csv file.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        ReadAFile myRead = new ReadAFile("src/Data/nomi.txt");
    }
}
