package GUI;

import Data.*;
import javafx.application.*;
import javafx.stage.*;

import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;

import java.util.Objects;
import java.util.Optional;


public class myApp extends Application {

    private final BorderPane parent = new BorderPane();

    @Override
    public void start(Stage stage) throws Exception {
        this.setupStage(stage);
    }

    @Override
    public void init() throws Exception {
        super.init();
        this.buildUI();
    }

    UserCatalog uc = new UserCatalog();
    BookCatalog bc = new BookCatalog();
    RentCatalog rc = new RentCatalog();
    ReadFile rf = new ReadFile("src/Files/library.txt",bc.getBookCatalog(),uc.getUserCatalog(),rc.getCatalog());

    //User Tab Elements
    Button displayBtn  = new Button("Display Users");
    Button btn2  = new Button("Sort By Surname/Name");
    Button clearBtn = new Button("Clear Area");
    TextArea ta1 = new TextArea("Click display to see the user List");

    //Book Tab Elements
    Button displayBooksBtn  = new Button("Display Books");
    Button BtnSort1  = new Button("Sort By Category/Publication Year");
    Button BtnSort2  = new Button("Sort By Publication Year");
    Button clearBooksBtn = new Button("Clear Area");
    TextArea booksTa = new TextArea("Click display to see the Book List");

    //Rent Tab Elements
    Button displayRentsBtn = new Button("Display Rents");
    Button clearRentsArea = new Button("Clear Area");
    Button returnBookBtn = new Button("Return Book");
    TextArea rentTa = new TextArea("Click display to see the rent List");
    Label returnLabel = new Label("ID of the book to be returned:");
    TextField returnBookID = new TextField("Insert Id");


    private void buildUI() {

        TabPane tabPane = new TabPane();
        Tab userTab = new Tab("Users");
        Tab BookTab = new Tab("Books");
        Tab rentTab = new Tab("Rents");

        //User Tab
        ta1.setEditable(false);
        HBox hb1 = new HBox(10,displayBtn,btn2,clearBtn);
        VBox vb1 = new VBox(10,ta1,hb1);
        displayBtn.setOnAction(e -> displayUsers(uc));
        btn2.setOnAction(e -> sortUsers(uc));
        clearBtn.setOnAction(e -> ta1.clear());


        //Book Tab
        booksTa.setEditable(false);
        HBox bookHb = new HBox(10,displayBooksBtn,BtnSort1,BtnSort2,clearBooksBtn);
        VBox bookVb = new VBox(10,booksTa,bookHb);
        displayBooksBtn.setOnAction(e -> displayBooks(bc));
        BtnSort1.setOnAction(e -> sortBooksCatPubYear(bc));
        BtnSort2.setOnAction(e -> sortBooksPubYear(bc));
        clearBooksBtn.setOnAction(e -> booksTa.clear());

        //Rent Tab
        rentTa.setEditable(false);

        HBox rentHb1 = new HBox(10, displayRentsBtn, clearRentsArea);
        HBox rentHb2 = new HBox(10, returnLabel, returnBookID,returnBookBtn);
        VBox rentVb = new VBox(10,rentTa,rentHb1,rentHb2);
        displayRentsBtn.setOnAction(e -> displayRent(rc,uc,bc));
        clearRentsArea.setOnAction(e -> rentTa.clear());
        returnBookBtn.setOnAction(e -> returnBook(rc,uc,bc));



        // Add content to tabs
        userTab.setContent(new BorderPane(vb1));
        BookTab.setContent(new BorderPane(bookVb));
        rentTab.setContent(new BorderPane(rentVb));


        //Set tab as non closable
        userTab.setClosable(false);
        BookTab.setClosable(false);
        rentTab.setClosable(false);

        // Add tabs to the TabPane
        tabPane.getTabs().addAll(userTab,BookTab,rentTab);

        // Add the TabPane to the BorderPane layout manager
        this.parent.setCenter(tabPane);

    }

    private void returnBook(RentCatalog rc, UserCatalog uc, BookCatalog bc) {

        Rent r = validateInput(rc);
        Alert alert;

        if (r == null){
            alert = setAlert("Invalid Input", "The input is not valid or the book inserted is not found! Retry", Alert.AlertType.ERROR);
            alert.showAndWait();
            returnBookID.clear();
            returnBookID.requestFocus();
        }else {
            String content = "Book succesfully returned" + "\n" + "Customer Name: " + uc.getUserById(r.getUserId()).getName() + " " + uc.getUserById(r.getUserId()).getSurname() +
                    "\n" + "Book: " + bc.getBookById(r.getBookId()).getTitle_author();

            alert = setAlert("Returned Book", content, Alert.AlertType.INFORMATION);
            alert.showAndWait();

            returnBookID.clear();
            rc.getCatalog().remove(r);
            displayRent(rc,uc,bc);

        }

    }

    /**
     *
     * @param rc -> rent catalog
     * @return null if input is empty or book not found in rent catalog,
     * the instance  of rent with corresponding book otherwise
     */
    private Rent validateInput(RentCatalog rc){

        String inputText = returnBookID.getText();
        int bookId;
        Rent ret;

        if(inputText == null | inputText.trim().isEmpty()) {
            return null;
        }

        try{
            bookId = Integer.parseInt(inputText.trim());
            ret = rc.getRentByBookId(bookId);
            return ret;
        }catch (Exception e){
            return null;
        }
    }

    private Alert setAlert(String title, String content, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);

        return alert;
    }

    private void displayRent(RentCatalog rc,UserCatalog uc, BookCatalog bc) {
        rentTa.clear();
        rentTa.appendText(rc.printCatalog(uc,bc));
    }

    private void sortBooksPubYear(BookCatalog bc) {
        bc.sortByPubYearDesc();
        displayBooks(bc);
    }

    private void sortBooksCatPubYear(BookCatalog bc) {
        bc.sortByCatDescPubYearAsc();
        displayBooks(bc);
    }

    private void displayBooks(BookCatalog bc) {
        booksTa.clear();
        booksTa.appendText(bc.toString());
    }

    private void sortUsers(UserCatalog uc) {
        uc.sortBySurAscNameAsc();
        displayUsers(uc);

    }

    private void displayUsers(UserCatalog uc) {
        ta1.clear();
        ta1.appendText(uc.toString());
    }

    private void setupStage(Stage stage) {

        Scene scene = new Scene(this.parent, 640.0, 480.0);

        // Set the stage title
        stage.setTitle("Book Store");

        // Set the stage scene
        stage.setScene(scene);

        // Center the stage on the screen
        stage.centerOnScreen();

        stage.setOnCloseRequest(e -> {
            e.consume();
            CloseApp(stage);
        });
        // Show the stage on the screen
        stage.show();

    }

    private void CloseApp(Stage stage) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Application Exit");
        String s = "Exiting App...";
        alert.setContentText(s);

        Optional<ButtonType> result = alert.showAndWait();

        if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
            System.out.println("You pressed OK button");
            stage.close();
        }
    }
}