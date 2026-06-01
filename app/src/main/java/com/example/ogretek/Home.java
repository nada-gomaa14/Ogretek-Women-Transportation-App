package com.example.ogretek;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.logout) {
            Toast.makeText(this, "You have logged out.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Home.this, Welcome.class);
            startActivity(intent);
            return true;
        } else
            return super.onOptionsItemSelected(item);
    }

    Button ride, profile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Workman.OneOfRequest();
        setContentView(R.layout.activity_home);
        ride = findViewById(R.id.ride);
        profile = findViewById(R.id.profile);

        ride.setOnClickListener(new View.OnClickListener() {   //button to move to ride page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this,Ride.class);
                startActivity(intent);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {   //button to move to profile page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this,Profile.class);
                startActivity(intent);
            }
        });
    }
}