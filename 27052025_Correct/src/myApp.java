import javafx.application.*;
import javafx.geometry.Pos;
import javafx.stage.*;

import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;


public class myApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    // Declare each graphic object
    Button btn, btn02;
    Label lbl01;
    static int count = 0;

    @Override
    public void start(Stage primaryStage) {
        // Create the button
        btn = new Button();
        btn02 = new Button("This is the second button");

        lbl01 = new Label("This is a label");

        // Adding a text to the Button
        btn.setText("Click me please!");

        // Define what to do when click on it
        btn.setOnAction(e -> buttonClick());
        btn02.setOnAction(e -> button02Click());

        // Add the button to a layout pane
        VBox pane = new VBox(10, btn,lbl01, btn02); //first argument is vertical spacing
        //HBox pane = new HBox(10, btn,lbl01, btn02);
        pane.setAlignment(Pos.CENTER);

        // Add the layout pane to a scene
        Scene scene = new Scene(pane, 300, 250);

        // Finalize and show the stage
        primaryStage.setScene(scene);
        primaryStage.setTitle("The Click Me App");
        primaryStage.show();
    }

    /**
     * What to do when I click the button
     *
     */
    public void buttonClick() {
        if (btn.getText() == "Click me please!") {
            btn.setText("You clicked me!");
        } else {
            btn.setText("Click me please!");
        }

        count = 0;
        lbl01.setText("The counter is: " + count);

    }

    public void button02Click(){
        lbl01.setText("The counter is: " + (++count));
    }
}
