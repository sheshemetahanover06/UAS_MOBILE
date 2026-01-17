package com.example.fashionshopping; // GANTI sesuai package kamu

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageView ivProfilePhoto, ivEditPhoto;
    TextView tvChangePhoto;
    EditText etName, etEmail, etPhone, etAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ivProfilePhoto = findViewById(R.id.ivProfilePhoto);
        ivEditPhoto = findViewById(R.id.ivEditPhoto);
        tvChangePhoto = findViewById(R.id.tvChangePhoto);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
    }
}
