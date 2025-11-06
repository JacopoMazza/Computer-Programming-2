package Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookCatalog {

    private List<Book> bookCatalog;

    public BookCatalog(){
        this.bookCatalog = new ArrayList<>();
    }

    public Book getBookById(int id){

       Book retBook = null;

        for(Book b: this.bookCatalog){
            if(b.getId() == id){
                retBook = b;
            }
        }
        return retBook;
    }

    public List<Book> getBookCatalog() {
        return bookCatalog;
    }

    public void setBookCatalog(List<Book> bookCatalog) {
        this.bookCatalog = bookCatalog;
    }

    @Override
    public String toString() {
        String ret = "";
        for(Book b: this.bookCatalog){
            ret += b + "\n";
        }

        return ret;
    }

    public void sortByCatDescPubYearAsc(){
        Collections.sort(this.bookCatalog);
    }

    public void sortByPubYearDesc(){
        Collections.sort(this.bookCatalog,
                new Comparator<>() {
                    @Override
                    public int compare(Book o1, Book o2) {
                        return o2.getPubYear() - o1.getPubYear();
                    }
                });
    }
}
