package Data;

import java.util.ArrayList;
import java.util.List;

public class RentCatalog {

    private ArrayList<Rent> catalog;

    public RentCatalog(){
        this.catalog = new ArrayList<>();
    }

    public void addRent(Rent r){
        catalog.add(r);
    }

    public void deleteRent(int rentId){
        for(int i = 0; i < catalog.size(); i++){
            if(catalog.get(i).getRentId() == rentId){
                catalog.remove(i);
            }
        }
    }

    public ArrayList<Rent> getCatalog() {
        return catalog;
    }

    public void setCatalog(ArrayList<Rent> catalog) {
        this.catalog = catalog;
    }


    public String printCatalog(UserCatalog uc, BookCatalog bc) {
        String ret = "";
        for(Rent r: this.catalog){
            ret += r.printRent(uc, bc) + "\n";
        }

        return ret;
    }

    public Rent getRentByBookId(int bookID){

        Rent ret = null;
        for (Rent r: this.catalog){
            if (r.getBookId() == bookID){
                ret = r;
            }
        }

        return ret;

    }
}
