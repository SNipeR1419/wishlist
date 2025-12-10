package com.example.whislist1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import javax.swing.*;

public class whislitst1Controller{
    @FXML
    private Label welcomeText;
    @FXML
    private TextField num1;
    @FXML
    private TextField num2;
    @FXML
    private TextField text;
    @FXML
    private Label amount;

    @FXML
    protected void onHelloButtonClick() {
            if ( amount.getText().isEmpty() || num1.getText().isEmpty() || num2.getText().isEmpty() ){
                amount.setText("Values haven't been filled out. Make sure to fill all values to get a " +
                        "calculation!");

            } else if (Double.parseDouble(num2.getText()) == 0) {
                amount.setText("You need to have a month amount greater then zero for a calculation.");
            } else{
                double number1 = Double.parseDouble(num1.getText());
                double number2 = Double.parseDouble(num2.getText());
                double finalAnswer = number1 / number2;
                amount.setText("To buy an '" + text.getText() + "', you need to save $"
                        + finalAnswer + " per month!");
                amount.setWrapText(true);


            }


        }
    }




