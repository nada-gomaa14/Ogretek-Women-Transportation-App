package com.example.ogretek;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Welcome extends AppCompatActivity {
    Button signup, login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        signup = findViewById(R.id.signup);
        login = findViewById(R.id.login);

        login.setOnClickListener(new View.OnClickListener() {   //button to move to log in page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Welcome.this,Login.class);
                startActivity(intent);
            }
        });

        signup.setOnClickListener(new View.OnClickListener() {   //button to move to sign up page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Welcome.this,Signup.class);
                startActivity(intent);
            }
        });
    }
}