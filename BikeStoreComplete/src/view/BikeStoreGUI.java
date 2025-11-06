package view;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.ReadFile;
import model.Sales;

import static javafx.application.Application.launch;

public class BikeStoreGUI extends Application {

    TextArea tapricelist ;
    Button   btnClear ;

    Button   btnRead ;
    Button   btnSort ;

    ReadFile myStore;
    Sales mySales;

    Button   btnBuy;
    TextField tfID;
    Label    lab01;
    Button  btnExit;

    TextArea taSales;


    @Override
    public void start(Stage primaryStage) {

        // ReadFile initialization is in the button action
        //initialize Sales
        mySales = new Sales();

        Button btn = new Button();
        tapricelist =  new TextArea();
        btnClear = new Button();
        btnClear.setText("Clear Area");
        btnRead = new Button();
        btnRead.setText("Clear and Read Prices");
        btnSort = new Button();
        btnSort.setText("Sort by XY");
        lab01 = new Label();
        lab01.setText("tell me what to sell:");
         btnBuy = new Button();
         btnBuy.setText("Buy");
         btnExit = new Button("Exit App");
         tfID = new TextField();

         //Sale
        taSales = new TextArea();





        btnClear.setOnAction(e-> cleararea());
        btnRead.setOnAction(e-> readPrice());
        btnSort.setOnAction(e->sort01());

        Tab tabPrices = new Tab("PriceList");
        Tab tabSells  = new Tab("Sells");
        tabPrices.setContent(tapricelist);
        tabSells.setContent(taSales);

        btnBuy.setOnAction(e->buybike());

        TabPane tabbed = new TabPane(tabPrices,tabSells);




        BorderPane root = new BorderPane();
        HBox hboxbtn = new HBox(10,btnClear,btnRead,btnSort);
        HBox hboxbuy = new HBox(10,lab01,tfID,btnBuy,btnExit);
        VBox vb = new VBox(10,hboxbtn,hboxbuy);

      //  VBox hboxStore = new VBox(5,tapricelist,taSales,taReceipt);

        root.setCenter(tabbed);
        root.setBottom(vb);
   //     root.setTop(hbo);

        Scene scene = new Scene(root, 640, 340);
        primaryStage.setTitle("My Bike Store");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void buybike() {
        String sid = tfID.getText();
        int myid = Integer.parseInt(sid);
        String ret = mySales.sellById(myid,1,myStore);
        taSales.appendText(ret+"\n");

    }


    private void sort01() {
        tapricelist.clear();
        myStore.sortWheelModel();
        tapricelist.appendText(myStore.toString());
    }

    private void readPrice() {
        tapricelist.clear();
        myStore = new ReadFile(
                "src/files/bike.txt"
        );
        tapricelist.appendText(myStore.toString());
    }

    private void cleararea() {
        tapricelist.clear();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
