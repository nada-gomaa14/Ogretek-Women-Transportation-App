package com.example.ogretek;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Profile extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.logout) {
            Toast.makeText(this, "You have logged out.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Profile.this, Welcome.class);
            startActivity(intent);
            return true;
        } else
            return super.onOptionsItemSelected(item);
    }
    TextView email;
    Button changePass, home, ride, logout;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        email = findViewById(R.id.em);
        changePass = findViewById(R.id.changePass);
        home = findViewById(R.id.h);
        ride = findViewById(R.id.ride);

        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
        email.setText(firebaseUser.getEmail());

        changePass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this,ForgetPassword.class);
                startActivity(intent);
            }
        });

        home.setOnClickListener(new View.OnClickListener() {   //button to move to home page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this,Home.class);
                startActivity(intent);
            }
        });

        ride.setOnClickListener(new View.OnClickListener() {   //button to move to ride page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this,Ride.class);
                startActivity(intent);
            }
        });
    }
}