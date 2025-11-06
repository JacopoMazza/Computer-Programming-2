package model;



import data.Bike;
import data.EBike;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ReadFile {
    List<Bike> catalog;

    public ReadFile(String s) {
        catalog = new ArrayList<Bike>();
        try {
            read(catalog, s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ReadFile() {
     catalog = new ArrayList<Bike>();
    }

    @Override
    public String toString() {
        String s="";
        for ( Bike b: catalog){
            s += b+"\n";
        }
        return s;
    }

    public Bike getElement(int i){
        return catalog.get(i);
    }

    public int getLength(){
        return catalog.size();
    }
    public Bike findElement(int id){
        Bike b = null;
        for (Bike i:catalog){
            if (i.getId() == id){
                return i;
            }
        }
        return b;
    }

    public void sortWheelModel(){
        Collections.sort(catalog, new Comparator<Bike>() {
            //Sort based on ascending order of dataLimit
            @Override
            public int compare(Bike obj1, Bike obj2) {

                int c = (int) (obj1.getWheelSize()-obj2.getWheelSize());
                if (c != 0) return c;
                return (int) (obj1.getModel().compareToIgnoreCase(obj2.getModel()));

            }
        });
    }

    public static void main(String[] args) throws IOException {
        //Readfile r = new Readfile();
          ReadFile r = new ReadFile(
                "src/files/bike.txt"
        );

        System.out.println("\nIteration through the list with Efor");
        System.out.println(r);


        r.sortWheelModel();
        System.out.println("\nonthefly WHEEL Sorted  and modelCatalog");
        System.out.println(r);

        System.out.println("For to test getElement");
        for(int i=0;i<r.getLength();i++){
            System.out.println(r.getElement(i));
        }

        System.out.println("Test search");
        Bike aa = r.findElement(101);
        System.out.println(aa);
        aa = r.findElement(202);
        System.out.println(aa);
        aa = r.findElement(301);
        System.out.println(aa);

    }


    private void read(List <Bike> cat, String csvFilePath) throws Exception {

        String line = null;
        BufferedReader bufferedReader = null;
//        String path = new File("src/it/unitn/cp2/file/conf.properties")
//                .getAbsolutePath();

        try {
            String path = new File(csvFilePath).getAbsolutePath();
            File csvFile = new File(path);
            FileReader fileReader = new FileReader(csvFile);
            //  FileReader fileReader = new FileReader(csvFile, StandardCharsets.UTF_8);
            bufferedReader = new BufferedReader(fileReader);

            System.out.println("sono qui!");
            while ((line = bufferedReader.readLine()) != null) {

                String[] csvLineElements = line.split(",");

//                for (int i = 0; i < csvLineElements.length; i++) {
//                    System.out.print(csvLineElements[i] + " , ");
//                }
//                System.out.println("");
                Bike nb;
                DateTimeFormatter dateTimeFormatter =
                        DateTimeFormatter.ofPattern("yyyy-MM-dd");
//                if(csvLineElements[0].charAt(0)   == '#') {
//                    //skip
//                }
                if (csvLineElements.length == 7) {
                    LocalDate ld =LocalDate.parse(csvLineElements[1], dateTimeFormatter);

                    double ws = (double) Double.parseDouble(csvLineElements[5]);
                    double c = (double) Double.parseDouble(csvLineElements[6]);
                    int id = (int) Integer.parseInt(csvLineElements[0]);
                    switch (csvLineElements[4].toLowerCase().trim()) {
                        case "road":
                            nb = new Bike(id, csvLineElements[2],csvLineElements[3], ws, c, Bike.bikeType.ROAD,ld);
                            break;
                        case "city":
                            nb = new Bike(id, csvLineElements[2],csvLineElements[3], ws, c, Bike.bikeType.CITYBIKE,ld);
                            break;
                        case "mtb":
                            nb = new Bike(id, csvLineElements[2], csvLineElements[3],ws, c, Bike.bikeType.MTB,ld);
                            break;
                        default:
                            nb = new Bike();
                            break;
                    }
                    cat.add(nb);

                }
                if (csvLineElements.length == 8 ) {
                    LocalDate ld =LocalDate.parse(csvLineElements[1], dateTimeFormatter);

                    double ws = (double) Double.parseDouble(csvLineElements[5]);
                    double c = (double) Double.parseDouble(csvLineElements[6]);
                    int id = (int) Integer.parseInt(csvLineElements[0]);
                    double batt = (double) Double.parseDouble(csvLineElements[7]);

                    switch (csvLineElements[4].toLowerCase().trim()) {
                        case "ebike":
                            nb = new EBike(id, csvLineElements[2], csvLineElements[3],ws, c, Bike.bikeType.ROAD, batt,ld);
                            break;
                        default:
                            nb = new EBike();
                            break;
                    }
                    cat.add(nb);
                }
            }
        }
        catch (IOException e) {
            System.out.println("Error Occured while parsing csv file." + e);
            e.printStackTrace();
        }
        catch (NumberFormatException e){
            System.out.println("Error Occured while parsing csv file numberformat");
            e.printStackTrace();
        }
        catch(DateTimeParseException e){
            System.out.println("Wrong Date");
            e.printStackTrace();
        }
        finally {
            bufferedReader.close();
        }

    }





}


