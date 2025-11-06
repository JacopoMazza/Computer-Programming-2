

import javafx.application.*;
import javafx.stage.*;

import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;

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

    //DEFINITION OF OBJECTS (Readfile and List of Sales)

    //First tab elements
    Button displayBtn  = new Button("Display In tab1");
    Button sortBtnTab1  = new Button("Sort in Tab1");
    Button clearBtn = new Button("Clear in tab1");
    TextArea ta1 = new TextArea("Default text tab1");


    //Second Tab Elements
    Button displayBtnTab2  = new Button("Display in tab2");
    Button BtnSortTab2  = new Button("Sort1 Tab 2");
    Button BtnSort2Tab2  = new Button("Sort2 Tab 2");
    Button clearTab2Btn = new Button("Clear Area");
    TextArea ta2 = new TextArea("Default Tab 2");

    //TAB 3 ELEMENTS
    Button displayBtnTab3 = new Button("Display Tab3");
    Button clearTab3 = new Button("Clear Area");
    Button saleBtn = new Button("Click to start operation");
    TextArea ta3 = new TextArea("Default Tab3");
    Label tab3Label = new Label("Info on input field");
    TextField inputTF = new TextField("Input Text");


    private void buildUI() {

        TabPane tabPane = new TabPane();
        Tab tab1 = new Tab("Tab1");
        Tab tab2 = new Tab("Tab2");
        Tab tab3 = new Tab("Tab3");


        //Tab 1 settings
        ta1.setEditable(false);
        HBox hb1 = new HBox(10,displayBtn,sortBtnTab1,clearBtn);
        VBox vb1 = new VBox(10,ta1,hb1);

        //Tab1 Button Actions
        displayBtn.setOnAction(e -> display(ta1,"Welcome in Tab1"));
        sortBtnTab1.setOnAction(e -> sortTab1());
        clearBtn.setOnAction(e -> ta1.clear());



        //TAB 2 SETTINGS
        ta2.setEditable(false);
        HBox hb2 = new HBox(10,displayBtnTab2,BtnSortTab2, BtnSort2Tab2,clearTab2Btn);
        VBox vb2 = new VBox(10,ta2,hb2);

        //TAB 2 BUTTON ACTIONS
        displayBtnTab2.setOnAction(e -> display(ta2,"Hello in Tab 2"));
        BtnSortTab2.setOnAction(e -> sort1Tab2());
        BtnSort2Tab2.setOnAction(e -> sort2Tab2());
        clearTab2Btn.setOnAction(e -> ta2.clear());

        //TAB 3 SETTINGS (SALES TAB)
        ta3.setEditable(false);
        HBox hb3 = new HBox(10, displayBtnTab3, clearTab3);
        HBox hb4 = new HBox(10, tab3Label, inputTF,saleBtn);
        VBox vb3 = new VBox(10,ta3,hb3,hb4);

        //TAB 3 BUTTON ACTIONS
        displayBtnTab3.setOnAction(e -> display(ta3,"Welcome in Tab3"));
        clearTab3.setOnAction(e -> ta3.clear());
        saleBtn.setOnAction(e -> saleBtnAction());



        // Add content to tabs
        tab1.setContent(new BorderPane(vb1));
        tab2.setContent(new BorderPane(vb2));
        tab3.setContent(new BorderPane(vb3));


        //Set tab as non closable
        tab1.setClosable(false);
        tab2.setClosable(false);
        tab3.setClosable(false);

        // Add tabs to the TabPane
        tabPane.getTabs().addAll(tab1,tab2,tab3);

        // Add the TabPane to the BorderPane layout manager
        this.parent.setCenter(tabPane);

    }

    private void saleBtnAction() {
        display(ta3,"Action performed!");
    }

    private void sort2Tab2() {
        //call sorting methods
        display(ta2,"");
    }

    private void sort1Tab2() {
        //call sorting method
        display(ta2,"");
    }

    private void sortTab1() {
        //call sorting method
        display(ta1,"");
    }

    private void display(TextArea ta, String content) {
        ta.clear();
        ta.appendText(content);
        //set ta1 text to the string given by readfile
    }


    private Alert setAlert(String title, String content, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);

        return alert;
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
            closeApp(stage);
        });
        // Show the stage on the screen
        stage.show();

    }

    private void closeApp(Stage stage) {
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