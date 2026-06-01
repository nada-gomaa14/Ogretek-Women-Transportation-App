package com.example.ogretek;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Login extends AppCompatActivity {
    ImageView back;

    EditText email, password;

    Button login;

    TextView alert, forgot;

    User user;

    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://ogretek-7c096-default-rtdb.firebaseio.com/");

    FirebaseAuth mAuth;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        back = findViewById(R.id.back);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        login = findViewById(R.id.log);
        alert = findViewById(R.id.alert);
        forgot = findViewById(R.id.forgot);
        mAuth = FirebaseAuth.getInstance();


        login.setOnClickListener(new View.OnClickListener() {   //button to log in and move to home page
            @Override
            public void onClick(View v) {
                String mail = String.valueOf(email.getText());
                String pass = String.valueOf(password.getText());

                if(mail.isEmpty() || pass.isEmpty())   //checking if all fields are filled
                    alert.setText("Please fill all requirements!");
                else {
                    user = new User(mail, pass);
                    boolean validity = user.accountValidation(mail, pass);

                    if (validity == true) {   //checking email and password validation and moving to home page
                        mAuth.signInWithEmailAndPassword(mail, pass)
                                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                    @Override
                                    public void onComplete(@NonNull Task<AuthResult> task) {
                                        if (task.isSuccessful()) {
                                            FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
                                            if(firebaseUser.isEmailVerified()){
                                                Toast.makeText(Login.this, "Login successful.", Toast.LENGTH_SHORT).show();
                                                startActivity(new Intent(Login.this, Home.class));
                                            }
                                            else{
                                                firebaseUser.sendEmailVerification();
                                                Toast.makeText(Login.this, "Check your email for verification.", Toast.LENGTH_SHORT).show();
                                            }
                                        } else {
                                            Toast.makeText(Login.this, "Login error."+task.getException().getMessage(),
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
                    } else
                        alert.setText("Incorrect email or password!");
                }
            }
        });

        forgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, ForgetPassword.class);
                startActivity(intent);
            }
        });

        back.setOnClickListener(new View.OnClickListener() {   //button to move back to welcome page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Welcome.class);
                startActivity(intent);
            }
        });
    }
}