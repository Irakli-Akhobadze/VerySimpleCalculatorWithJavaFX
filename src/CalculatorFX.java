import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorFX extends Application {

    @Override
    public void start(Stage stage) {
        VBox box = new VBox();
        TextField firstNumber = new TextField();
        firstNumber.setPromptText("შეიყვანეთ პირველი რიცხვი");
        TextField secondNumber = new TextField();
        secondNumber.setPromptText("შეიყვანე მეორე რიცხვი");
        Button add = new Button("+");
        Button subtract =  new Button("-");
        Button divide = new Button("/");
        Button multiply = new Button("*");
        Label result = new Label();
        box.getChildren().addAll(firstNumber, secondNumber, add, subtract, divide, multiply, result);
        
        add.setOnAction(e -> {
        		double first = Double.valueOf(firstNumber.getText());
        		double second = Double.valueOf(secondNumber.getText());
        		result.setText("Result: " + (first + second));
        });
        
        subtract.setOnAction(e -> {
        		double first = Double.valueOf(firstNumber.getText());
        		double second = Double.valueOf(secondNumber.getText());
        		result.setText("Result: " + (first - second));
        });
        
        divide.setOnAction(e -> {
        		double first = Double.valueOf(firstNumber.getText());
        		double second = Double.valueOf(secondNumber.getText());
        		if (second == 0) {
        			result.setText("cannot be divided by 0!");
        		} else {
        			result.setText("Result: " + (first / second));
        		}
        		
        });
        
        multiply.setOnAction(e -> {
	    		double first = Double.valueOf(firstNumber.getText());
	    		double second = Double.valueOf(secondNumber.getText());
	    		result.setText("Result: " + (first * second));
        });
        
        Scene sc = new Scene(box);
        stage.setScene(sc);
        stage.show();
        
        
    }

    public static void main(String[] args) {
        launch(args);
    }
}