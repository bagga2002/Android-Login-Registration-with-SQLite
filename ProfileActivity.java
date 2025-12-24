package com.example.crudoperations;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnUpdate, btnDelete;
    DBHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etNewPassword);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        helper = new DBHelper(this);

        String email = getIntent().getStringExtra("USER_EMAIL");
        etEmail.setText(email);
        etEmail.setEnabled(false);

        btnUpdate.setOnClickListener(v -> {
            boolean updated = helper.changePassword(
                    email,
                    etPassword.getText().toString()
            );

            Toast.makeText(this,
                    updated ? "Password Changed" : "Update Failed",
                    Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            helper.removeUser(email);
            Toast.makeText(this, "Account Deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
