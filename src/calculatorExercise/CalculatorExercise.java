package calculatorExercise;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextArea;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CalculatorExercise extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
    	  clearHistoryFile();
        Label l1 = new Label("Number 1:");
        TextField tf1 = new TextField();
        tf1.setPromptText("Enter first number");
        tf1.setFocusTraversable(false);

        Label l2 = new Label("Number 2:");
        TextField tf2 = new TextField();
        tf2.setPromptText("Enter second number");
        tf2.setFocusTraversable(false);

        Button add = new Button("+");
        Button sub = new Button("-");
        Button mul = new Button("*");
        Button div = new Button("/");

        Label result = new Label("Result:");
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setFocusTraversable(false);

        Button clear = new Button("Clear");
        Button history = new Button("History");

        Label historyTitle = new Label("History:");
        TextArea historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefHeight(100);

    

        add.setPrefSize(80, 35);
        sub.setPrefSize(80, 35);
        mul.setPrefSize(80, 35);
        div.setPrefSize(80, 35);

        clear.setPrefSize(120, 35);
        history.setPrefSize(120, 35);

        tf1.setPrefWidth(200);
        tf2.setPrefWidth(200);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(60, 30, 30, 30));

        grid.add(l1, 0, 0);
        grid.add(tf1, 1, 0, 4, 1);

        grid.add(l2, 0, 1);
        grid.add(tf2, 1, 1, 4, 1);

        grid.add(add, 0, 2);
        grid.add(sub, 1, 2);
        grid.add(mul, 2, 2);
        grid.add(div, 3, 2);

        grid.add(result, 0, 3, 4, 1);
        GridPane.setHalignment(result, HPos.CENTER);
        grid.add(resultField, 0, 4, 4, 1);
        
        HBox actionButtons = new HBox(15);
        actionButtons.setAlignment(Pos.CENTER);
        actionButtons.getChildren().addAll(clear, history);
        grid.add(actionButtons, 0, 5, 4, 1);
        grid.add(historyTitle, 0, 7, 4, 1);
        grid.add(historyArea, 0, 8, 4, 1);
        GridPane.setHalignment(historyTitle, HPos.CENTER);
        
        add.setOnAction(e -> performOperation(tf1, tf2, resultField, "+"));
        sub.setOnAction(e -> performOperation(tf1, tf2, resultField, "-"));
        mul.setOnAction(e -> performOperation(tf1, tf2, resultField, "*"));
        div.setOnAction(e -> performOperation(tf1, tf2, resultField, "/"));

        history.setOnAction(e->{

            historyArea.setText(loadHistory());

        });
        
        clear.setOnAction(e -> {

            tf1.clear();
            tf2.clear();
            resultField.clear();
            historyArea.clear();

        });
        Scene scene = new Scene(grid, 450, 430);

        stage.setTitle("JavaFX Calculator With History");
        stage.setScene(scene);
        stage.show();
    }
    
    
    private boolean isValidInput(String n1, String n2) {

        if (n1.isEmpty() || n2.isEmpty()) {
            return false;
        }

        try {
            Double.parseDouble(n1);
            Double.parseDouble(n2);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private double calculate(double n1, double n2, String op) {

        switch (op) {
            case "+":
                return n1 + n2;

            case "-":
                return n1 - n2;

            case "*":
                return n1 * n2;

            case "/":
                return n1 / n2;
        }

        return 0;
    }
    private void saveHistory(String text){

        try{

            FileWriter writer =
                    new FileWriter("history.txt",true);

            writer.write(text+"\n");

            writer.close();

        }

        catch(IOException e){

            e.printStackTrace();

        }

    }
    
    private void performOperation(TextField tf1,
            TextField tf2,
            TextField resultField,
            String op){

String n1 = tf1.getText().trim();
String n2 = tf2.getText().trim();

if(!isValidInput(n1,n2)){
resultField.setText("Please enter valid numbers");
return;
}

double num1 = Double.parseDouble(n1);
double num2 = Double.parseDouble(n2);

if(op.equals("/") && num2==0){
resultField.setText("Cannot divide by zero");
return;
}
double result = calculate(num1,num2,op);

resultField.setText(String.valueOf(result));

String operation =
        num1 + " " + op + " " + num2 +
        " = " + result;

saveHistory(operation);


}
    private String loadHistory(){
    	 String history = "";

    	    try {
    	        BufferedReader reader =
    	                new BufferedReader(new FileReader("history.txt"));

    	        String line;

    	        while ((line = reader.readLine()) != null) {
    	            history += line + "\n";
    	        }

    	        reader.close();

    	    } catch (IOException e) {
    	        return "No operations have been done yet";
    	    }

    	    if (history.isEmpty()) {
    	        return "No operations have been done yet";
    	    }

    	    return history;
        
    }
    private void clearHistoryFile() {
        try {
            FileWriter writer = new FileWriter("history.txt", false);
            writer.write("");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}