package com.example.calculatorapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvResults;

    String currentInput = "";
    double firstNumber = 0;
    String operator = "";
    boolean hasDot = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // TextView
        tvResults = findViewById(R.id.tvResults);

        // Number Buttons
        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);

        // Operator Buttons
        Button btnadd = findViewById(R.id.btnadd);
        Button btnminus = findViewById(R.id.btnminus);
        Button btnmultiply = findViewById(R.id.btnmultiply);
        Button btndivide = findViewById(R.id.btndivide);

        // Other Buttons
        Button btndot = findViewById(R.id.btndot);
        Button btnequal = findViewById(R.id.btnequal);
        Button btnclear = findViewById(R.id.btnclear);


        // NUMBER BUTTONS

        btn0.setOnClickListener(v -> {
            currentInput += "0";
            tvResults.setText(currentInput);
        });

        btn1.setOnClickListener(v -> {
            currentInput += "1";
            tvResults.setText(currentInput);
        });

        btn2.setOnClickListener(v -> {
            currentInput += "2";
            tvResults.setText(currentInput);
        });

        btn3.setOnClickListener(v -> {
            currentInput += "3";
            tvResults.setText(currentInput);
        });

        btn4.setOnClickListener(v -> {
            currentInput += "4";
            tvResults.setText(currentInput);
        });

        btn5.setOnClickListener(v -> {
            currentInput += "5";
            tvResults.setText(currentInput);
        });

        btn6.setOnClickListener(v -> {
            currentInput += "6";
            tvResults.setText(currentInput);
        });

        btn7.setOnClickListener(v -> {
            currentInput += "7";
            tvResults.setText(currentInput);
        });

        btn8.setOnClickListener(v -> {
            currentInput += "8";
            tvResults.setText(currentInput);
        });

        btn9.setOnClickListener(v -> {
            currentInput += "9";
            tvResults.setText(currentInput);
        });


        // DECIMAL POINT

        btndot.setOnClickListener(v -> {
            if (!hasDot) {
                currentInput += ".";
                tvResults.setText(currentInput);
                hasDot = true;
            }
        });


        // ADD

        btnadd.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = "+";
                currentInput = "";
                hasDot = false;
            }
        });


        // SUBTRACT

        btnminus.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = "-";
                currentInput = "";
                hasDot = false;
            }
        });


        // MULTIPLY

        btnmultiply.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = "*";
                currentInput = "";
                hasDot = false;
            }
        });


        // DIVIDE

        btndivide.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = "/";
                currentInput = "";
                hasDot = false;
            }
        });


        // EQUAL BUTTON

        btnequal.setOnClickListener(v -> {

            if (!currentInput.isEmpty()) {

                double secondNumber =
                        Double.parseDouble(currentInput);

                double result = 0;

                switch (operator) {

                    case "+":
                        result = firstNumber + secondNumber;
                        break;

                    case "-":
                        result = firstNumber - secondNumber;
                        break;

                    case "*":
                        result = firstNumber * secondNumber;
                        break;

                    case "/":

                        if (secondNumber == 0) {
                            tvResults.setText("Error");
                            return;
                        }

                        result = firstNumber / secondNumber;
                        break;
                }

                tvResults.setText(String.valueOf(result));
            }
        });


        // CLEAR BUTTON

        btnclear.setOnClickListener(v -> {

            currentInput = "";
            firstNumber = 0;
            operator = "";
            hasDot = false;

            tvResults.setText("0");
        });

    }
}