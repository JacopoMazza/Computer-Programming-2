package Data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ReadFile {



    public ReadFile(String filePath,List<Book> bookCatalog,List<User> userCatalog,List<Rent> rentCatalog){

        try {
            this.read(bookCatalog,userCatalog,rentCatalog,filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    /*public void sortWheelModel(){
        Collections.sort(catalog, new Comparator<Bike>() {
            //Sort based on ascending order of dataLimit
            @Override
            public int compare(Bike obj1, Bike obj2) {

                int c = (int) (obj1.getWheelSize()-obj2.getWheelSize());
                if (c != 0) return c;
                return (int) (obj1.getModel().compareToIgnoreCase(obj2.getModel()));

            }
        });
    }*/




    private void read(List<Book> bookCatalog,List<User> userCatalog,List<Rent> rentCatalog, String filePath) throws Exception {

        String line = null;
        BufferedReader bufferedReader = null;

        try {

            //file preparation
            String absPath = new File(filePath).getAbsolutePath();
            File fileToParse = new File(absPath);
            FileReader fileReader = new FileReader(fileToParse, StandardCharsets.UTF_8);
            bufferedReader = new BufferedReader(fileReader);

            while ((line = bufferedReader.readLine()) != null) {

                //split line just readed
                String[] csvLineElements = line.split("\\|");

                //print line fields


                Book newBook;
                User newUser;
                Rent newRent;

                //Record is a User
                if (csvLineElements.length == 2) {

                    int userId = Integer.parseInt(csvLineElements[0].trim());
                    String[] fullNameElements = csvLineElements[1].trim().split("\\s+");
                    String name = fullNameElements[0].trim();
                    String surname = fullNameElements[1].trim();

                    newUser = new User(name, surname, userId);
                    userCatalog.add(newUser);

                    //Record is a Book
                } else if (csvLineElements.length == 5) {

                    int bookId = Integer.parseInt(csvLineElements[0]);
                    int year = Integer.parseInt(csvLineElements[1].trim());
                    String title = csvLineElements[2].trim();
                    String publisher = csvLineElements[3].trim();
                    String category = csvLineElements[4].trim();


                    newBook = new Book(bookId, title, year, publisher, category);
                    bookCatalog.add(newBook);

                    //Record is a Rent
                } else if (csvLineElements.length == 4) {

                    int rentId = Integer.parseInt(csvLineElements[0]);
                    int userId = Integer.parseInt(csvLineElements[1].trim());
                    int bookId = Integer.parseInt(csvLineElements[3]);
                    String date = csvLineElements[2];

                    newRent = new Rent(rentId, userId, bookId, date);
                    rentCatalog.add(newRent);
                }

            }
        } catch (IOException e) {
            System.out.println("Error Occured while parsing csv file.");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Error Occured while parsing csv file numberformat");
            e.printStackTrace();
        } finally {
            bufferedReader.close();
        }

    }

    public static void main(String[] args) {

        BookCatalog bc = new BookCatalog();
        UserCatalog uc = new UserCatalog();
        RentCatalog rc = new RentCatalog();

        ReadFile rf = new ReadFile("src/Files/library.txt",bc.getBookCatalog(),uc.getUserCatalog(),rc.getCatalog());

        bc.sortByCatDescPubYearAsc();
        System.out.println(bc);

        bc.sortByPubYearDesc();
        System.out.println(bc);


    }

}
