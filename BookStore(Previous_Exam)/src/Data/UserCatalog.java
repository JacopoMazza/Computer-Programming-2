package Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserCatalog {
    private List<User> userCatalog;

    public UserCatalog(){
        this.userCatalog = new ArrayList<>();
    }

    public User getUserById(int id){

        User retUser = null;

        for(User u: this.userCatalog){
            if(u.getId() == id){
                retUser = u;
            }
        }
        return retUser;
    }

    @Override
    public String toString() {
        String ret = "";
        for(User u: this.userCatalog){
            ret += u + "\n";
        }

        return ret;
    }

    public List<User> getUserCatalog() {
        return userCatalog;
    }

    public void setUserCatalog(List<User> userCatalog) {
        this.userCatalog = userCatalog;
    }

    public void sortBySurAscNameAsc(){
        Collections.sort(this.userCatalog);
    }


}
