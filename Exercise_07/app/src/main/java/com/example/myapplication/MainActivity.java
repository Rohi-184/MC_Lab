package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View loginLayout = findViewById(R.id.loginLayout);
        View welcomeLayout = findViewById(R.id.welcomeLayout);
        EditText user = findViewById(R.id.username);
        EditText pass = findViewById(R.id.password);
        TextView welcomeText = findViewById(R.id.welcomeText);

        findViewById(R.id.login).setOnClickListener(v -> {
            String u = user.getText().toString();
            if (u.equals("admin") && pass.getText().toString().equals("1234")) {
                welcomeText.setText("Welcome " + u + "!");
                loginLayout.setVisibility(View.GONE);
                welcomeLayout.setVisibility(View.VISIBLE);
            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.backBtn).setOnClickListener(v -> {
            welcomeLayout.setVisibility(View.GONE);
            loginLayout.setVisibility(View.VISIBLE);
        });
    }
}
