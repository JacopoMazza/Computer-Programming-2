package Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

public class Rent {

    private int rentId;
    private int userId;
    private int bookId;
    private LocalDate dateOfRent;

    public Rent(int rentId, int userId, int bookId, LocalDate dateOfRent) {
        this.rentId = rentId;
        this.userId = userId;
        this.bookId = bookId;
        this.dateOfRent = dateOfRent;
    }

    public Rent(int rentId, int userId, int bookId, String dateOfRent) {
        this.rentId = rentId;
        this.userId = userId;
        this.bookId = bookId;

        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try {
            this.dateOfRent = LocalDate.parse(dateOfRent,format);

        } catch (Exception e) {
            this.dateOfRent = LocalDate.now();
            System.out.println("Default Date Initialized");
        }
    }


    public int getRentId() {
        return rentId;
    }

    public void setRentId(int rentId) {
        this.rentId = rentId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public LocalDate getDateOfRent() {
        return dateOfRent;
    }

    public void setDateOfRent(LocalDate dateOfRent) {
        this.dateOfRent = dateOfRent;
    }

    public String printRent(UserCatalog uc, BookCatalog bc){

        User cust = uc.getUserById(this.userId);
        Book book = bc.getBookById(this.bookId);

        String custFullName = cust.getName() + " " + cust.getSurname();

        return String.format("IDRent: %3d Customer:\t%50s Date: %10s BookID: %7d Book: %200s ", this.rentId,custFullName,this.dateOfRent, book.getId(), book.getTitle_author()  );
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if (obj.getClass() != this.getClass()) return false;
        return ((Rent)obj).getRentId() == this.getRentId();
    }
}
