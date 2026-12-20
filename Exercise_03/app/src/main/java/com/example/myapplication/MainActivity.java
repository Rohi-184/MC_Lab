package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText n1, n2;
    TextView result;
    Button add, sub, mul, div;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        n1 = findViewById(R.id.n1);
        n2 = findViewById(R.id.n2);
        result = findViewById(R.id.result);
        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);

        add.setOnClickListener(v -> calculate("+"));
        sub.setOnClickListener(v -> calculate("-"));
        mul.setOnClickListener(v -> calculate("*"));
        div.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String operator) {
        String first = n1.getText().toString().trim();
        String second = n2.getText().toString().trim();

        if (first.isEmpty() || second.isEmpty()) {
            result.setText("Enter both numbers");
            return;
        }

        try {
            double a = Double.parseDouble(first);
            double b = Double.parseDouble(second);
            double answer;

            switch (operator) {
                case "+":
                    answer = a + b;
                    break;
                case "-":
                    answer = a - b;
                    break;
                case "*":
                    answer = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    answer = a / b;
                    break;
                default:
                    return;
            }
            result.setText("Result: " + answer);
        } catch (NumberFormatException e) {
            result.setText("Enter valid numbers");
        }
    }
}
