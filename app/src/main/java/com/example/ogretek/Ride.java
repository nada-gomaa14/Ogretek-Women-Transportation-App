package com.example.ogretek;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class Ride extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.logout) {
            Toast.makeText(this, "You have logged out.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Ride.this, Welcome.class);
            startActivity(intent);
            return true;
        } else
            return super.onOptionsItemSelected(item);
    }

    Button home, profile, book;

    RadioGroup station, payment;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride);
        station = findViewById(R.id.station);
        payment = findViewById(R.id.payment);
        home = findViewById(R.id.h);
        profile = findViewById(R.id.profile);
        book = findViewById(R.id.book);

        book.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(station.getCheckedRadioButtonId() == -1 || payment.getCheckedRadioButtonId() == -1)
                    Toast.makeText(Ride.this, "Select station and payment method.", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(Ride.this, "Ride booked successfully.", Toast.LENGTH_SHORT).show();
            }
        });

        home.setOnClickListener(new View.OnClickListener() {   //button to move to home page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Ride.this, Home.class);
                startActivity(intent);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {   //button to move to profile page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Ride.this, Profile.class);
                startActivity(intent);
            }
        });

    }
}