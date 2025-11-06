package Data;

import java.util.Comparator;

public class Book implements Comparable<Book>{
    private int Id;
    private String title_author;
    private int pubYear;
    private String publisher;
    private String category;

    public Book(int id, String title_author, int pubYear, String publisher, String category) {
        Id = id;
        this.title_author = title_author;
        this.pubYear = pubYear;
        this.publisher = publisher;
        this.category = category;
    }

    public Book() {
        this.Id = 0;
        this.category = "NA";
        this.publisher = "NA";
        this.pubYear = 0;
        this.title_author = "NA";
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getTitle_author() {
        return title_author;
    }

    public void setTitle_author(String title_author) {
        this.title_author = title_author;
    }

    public int getPubYear() {
        return pubYear;
    }

    public void setPubYear(int pubYear) {
        this.pubYear = pubYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Book: %7d %4d - %15s  %15s - %60s", this.Id, this.pubYear, this.category, this.publisher, this.title_author);

    }


    @Override
    public int compareTo(Book o) {
        int ret = o.getCategory().compareToIgnoreCase(this.category);
        if(ret != 0){
            return ret;
        }else {
            return this.pubYear - o.getPubYear();
        }
    }


}
