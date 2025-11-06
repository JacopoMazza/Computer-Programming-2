import javafx.application.Application;


import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;




public class dialog04a extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    // Definition of buttons
    Button btn01;
    Button btn02;
    Button btn03;
    int counter =0;
    Stage myStage;

    Button btn21;
    Button btn22;
    TextArea ta01;

    @Override
    public void start(Stage primaryStage) {

        btn01 = new Button("This is the first Nutton");
        btn02 = new Button("click nb:"+counter+" times");
        btn03 = new Button("Close app");
        btn02.setOnAction(e -> btnClickAction());
        btn01.setOnAction(e -> Alert01());

        btn21 = new Button("Press me!");
        btn21.setOnAction(e -> modifyTa01());
        btn22 = new Button("Clear Text Area");
        btn22.setOnAction(e -> onClickBtn22());
        ta01 = new TextArea();
        ta01.setEditable(false);
        ta01.setText("Default Text\n");
        VBox pane3 = new VBox(10, ta01, btn21,btn22);

        // First vertical box of buttons
        VBox pane01 = new VBox(10,btn01,btn02,btn03);
        //pane01.setAlignment(CENTER);
        //pane01.setAlignment(Pos.CENTER);


        // second row of button
        Button btn11 = new Button("second row button");
        Button btn12 = new Button("click nb:"+counter+" times");
        Button btn13 = new Button("Close app right");
        btn12.setOnAction(e -> btnClickAction());
        btn13.setOnAction(e -> CloseApp());

        VBox pane02 = new VBox(10,btn11,btn12,btn13);
        //pane02.setAlignment(VPos.CENTER);

        // Now I set two rows of buttons inside a flow Pane
        // (Horizontal/Vertical depending on the size of the windows
        FlowPane hbox = new FlowPane(pane3);
        //hbox.setAlignment(CENTER);

        // Setup of the Scene
        Scene myScene = new Scene(hbox,400,300);

        myStage = primaryStage;
        myStage.setTitle("My Button App");
        myStage.setScene(myScene);
        myStage.setMinHeight(200);
        myStage.setMinWidth(200);
        // Override of the X button to call the loseApp method
        myStage.setOnCloseRequest(
                e -> { e.consume();
                    CloseApp ();}
        );

        myStage.show();

    }

    private void CloseApp() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Application Exit");
        String s = "Confirm to clear text in text field !";
        alert.setContentText(s);

        Optional<ButtonType> result = alert.showAndWait();

        if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
            System.out.println("You pressed OK button");
            myStage.close();
        }
    }

    private void Alert01() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("titleTxt");
        alert.setHeaderText("Information Alert");
        String s ="This is an example of JavaFX 8 Dialogs... ";
        alert.setContentText(s);
        alert.show();

    }

    private void btnClickAction() {
        counter++;
        System.out.println("The counter is" + counter);
        btn02.setText("This has been clicked: "+ counter +" Times");
    }

    private int jj = 0;
    private void modifyTa01(){
        String s = String.format("The pointer is: %d\n",++jj );
        ta01.appendText(s);
    }

    private void onClickBtn22(){
        jj = 0;
        ta01.clear();
    }
}
