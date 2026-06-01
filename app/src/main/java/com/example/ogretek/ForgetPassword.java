package com.example.ogretek;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

public class ForgetPassword extends AppCompatActivity {
    ImageView back;

    TextView email, alert;

    Button reset;

    FirebaseAuth myAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);
        alert = findViewById(R.id.alert);
        email = findViewById(R.id.rMail);
        back = findViewById(R.id.back);
        reset = findViewById(R.id.reset);
        myAuth = FirebaseAuth.getInstance();

        reset.setOnClickListener(new View.OnClickListener() {   //button to move back to welcome page
            @Override
            public void onClick(View v) {
                String m = email.getText().toString().trim();
                if(m.isEmpty()){
                    alert.setText("Email cannot be empty!");
                    email.requestFocus();
                    return;
                }
                else if(!Patterns.EMAIL_ADDRESS.matcher(m).matches()){
                    alert.setText("Enter valid email!");
                    email.requestFocus();
                    return;
                }
                else{
                    myAuth.sendPasswordResetEmail(m).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if(task.isSuccessful()){
                                Toast.makeText(ForgetPassword.this, "Check your email to reset password.", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(ForgetPassword.this, Login.class);
                                startActivity(intent);
                            }
                            else{
                                Toast.makeText(ForgetPassword.this, "Try again.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
            }
        });

        back.setOnClickListener(new View.OnClickListener() {   //button to move back to welcome page
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgetPassword.this, Welcome.class);
                startActivity(intent);
            }
        });
    }
}