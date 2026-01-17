package com.example.fashionshopping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentSuccessActivity extends BaseActivity {

    Button btnBackToHome;

    // Navbar
    ImageView btnHome, btnCart, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_success);

        // ===== INIT VIEW =====
        btnBackToHome = findViewById(R.id.btnBackToHome);

        btnHome = findViewById(R.id.btnHome);
        btnCart = findViewById(R.id.btnCart);
        btnProfile = findViewById(R.id.btnProfile);

        // ===== BUTTON KEMBALI KE BERANDA =====
        btnBackToHome.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentSuccessActivity.this, ProdukActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // ===== NAVBAR =====
        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(PaymentSuccessActivity.this, ProdukActivity.class));
            finish();
        });

        btnCart.setOnClickListener(v -> {
            startActivity(new Intent(PaymentSuccessActivity.this, CartActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(PaymentSuccessActivity.this, ProfileActivity.class));
        });
    }
}
