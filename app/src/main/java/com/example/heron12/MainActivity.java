package com.example.heron12; // Replace with your package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize the buttons
        Button superButtonLogin = findViewById(R.id.superButtonLogin);
        Button superButtonSignUp = findViewById(R.id.superButtonSignUp);

        // Set click listener for Login button
        superButtonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent to navigate to LoginActivity
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        // Set click listener for Sign Up button
        superButtonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent to navigate to LoginActivity (you can replace this with SignUpActivity when ready)
                Intent intent = new Intent(MainActivity.this, LoginActivity.class); // Can replace with SignUpActivity later
                startActivity(intent);
            }
        });
    }
}
