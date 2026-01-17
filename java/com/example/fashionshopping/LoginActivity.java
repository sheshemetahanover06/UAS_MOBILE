package com.example.fashionshopping;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends BaseActivity {

    private EditText etEmail, etPassword;
    private Button btnSimpan;
    private ImageView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        // SESUAIKAN dengan nama XML kamu

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSimpan = findViewById(R.id.btnSimpan);
        backButton = findViewById(R.id.backButton);

        // Tombol back
        backButton.setOnClickListener(v -> finish());

        // Tombol login
        btnSimpan.setOnClickListener(v -> login());
    }

    private void login() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validasi
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email wajib diisi");
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password wajib diisi");
            etPassword.requestFocus();
            return;
        }

        // LOGIN BERHASIL (dummy)
        Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(LoginActivity.this, ProdukActivity.class);
        startActivity(intent);
        finish();
    }
}
