package com.example.crudoperations;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    EditText etUsername, etEmail, etPassword, etDob;
    Button btnCreate;
    DBHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etDob = findViewById(R.id.etDOB);
        btnCreate = findViewById(R.id.btnSignUp);

        helper = new DBHelper(this);

        btnCreate.setOnClickListener(v -> {
            boolean created = helper.addUser(
                    etUsername.getText().toString(),
                    etEmail.getText().toString(),
                    etPassword.getText().toString(),
                    etDob.getText().toString()
            );

            Toast.makeText(this,
                    created ? "User Registered" : "Email Already Exists",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
