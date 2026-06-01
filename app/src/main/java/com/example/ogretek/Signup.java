package com.example.ogretek;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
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
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Signup extends AppCompatActivity {
    ImageView back;
    EditText first, last, email, password, password2;

    TextView alert;

    Button signup;

    User user;

    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://ogretek-7c096-default-rtdb.firebaseio.com/");

    FirebaseAuth mAuth;

    @SuppressLint({"CutPasteId", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        back = findViewById(R.id.back);
        first = findViewById(R.id.first);
        last = findViewById(R.id.last);
        email = findViewById(R.id.mail);
        password = findViewById(R.id.pass);
        password2 = findViewById(R.id.verify);
        signup = findViewById(R.id.sign);
        alert = findViewById(R.id.alert);
        mAuth = FirebaseAuth.getInstance();

        signup.setOnClickListener(new View.OnClickListener(){   //button to sign up and move to home page
            @Override
            public void onClick(View v) {
                //saving inputs inserted from user
                String fname = String.valueOf(first.getText());
                String lname = String.valueOf(last.getText());
                String mail = String.valueOf(email.getText());
                String passW = String.valueOf(password.getText());
                String passV = String.valueOf(password2.getText());

                if(fname.isEmpty() || lname.isEmpty() || mail.isEmpty() || passW.isEmpty() || passV.isEmpty())   //checking if all fields are filled
                    alert.setText("Please fill all requirements!");
                else {
                    user = new User(fname, lname, mail, passW);

                    boolean validity;
                    if(!user.nameValidation(fname, lname)) {
                        validity = false;
                        alert.setText("Verify name is only letters!");
                        first.requestFocus();
                        last.requestFocus();
                    } else if(!user.accountValidation(mail, passW)) {
                        validity = false;
                        alert.setText("Incorrect email or password!");
                        email.requestFocus();
                        password.requestFocus();
                    } else {
                        alert.setText("");
                        if (passV.equals(passW)){   //checking both passwords are the same and moving to home page
                            mAuth.createUserWithEmailAndPassword(mail, passW).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    if (task.isSuccessful()) {
                                        databaseReference.child("Users").child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                                            .child("Email").setValue(mail);
                                        databaseReference.child("Users").child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                                            .child("Password").setValue(passW);
                                        Toast.makeText(Signup.this, "Account created", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(Signup.this, Home.class));
                                        finish();
                                    } else {
                                        Toast.makeText(Signup.this, "Signup error."+task.getException().getMessage(),
                                                Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                        } else {
                            alert.setText("Verify both passwords are the same!");
                            password.requestFocus();
                            password2.requestFocus();
                        }
                    }
                }
            }
        });

        back.setOnClickListener(new View.OnClickListener() {   //button to move back to welcome page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Signup.this,Welcome.class);
                startActivity(intent);
            }
        });
    }
}