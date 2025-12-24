package com.example.crudoperations;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnRegister, btnRemove;
    DBHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnSignIn);
        btnRegister = findViewById(R.id.btnSignUp);
        btnRemove = findViewById(R.id.btnDelete);

        helper = new DBHelper(this);

        btnLogin.setOnClickListener(v -> {
            boolean success = helper.loginUser(
                    etEmail.getText().toString(),
                    etPassword.getText().toString()
            );

            if (success) {
                Intent intent = new Intent(this, ProfileActivity.class);
                intent.putExtra("USER_EMAIL", etEmail.getText().toString());
                startActivity(intent);
            } else {
                Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, SignUpActivity.class)));

        btnRemove.setOnClickListener(v -> {
            boolean deleted = helper.removeUser(etEmail.getText().toString());
            Toast.makeText(this,
                    deleted ? "User Removed" : "No User Found",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
