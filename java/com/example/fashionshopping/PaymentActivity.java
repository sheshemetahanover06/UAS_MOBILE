package com.example.fashionshopping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends BaseActivity {

    // TextView rincian
    TextView tvSubtotal, tvShipping, tvServiceFee, tvDiscount, tvTotal;

    // Button bayar
    Button btnPay;

    // Navbar
    ImageView btnHome, btnCart, btnProfile;

    int subtotal;
    int shipping = 3500;
    int serviceFee = 2000;
    int discount = 3500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        // ===== INIT VIEW =====
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvShipping = findViewById(R.id.tvShipping);
        tvServiceFee = findViewById(R.id.tvServiceFee);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvTotal = findViewById(R.id.tvTotal);

        btnPay = findViewById(R.id.btnPay);

        // Navbar
        btnHome = findViewById(R.id.btnHome);
        btnCart = findViewById(R.id.btnCart);
        btnProfile = findViewById(R.id.btnProfile);

        // ===== AMBIL TOTAL DARI CART =====
        subtotal = getIntent().getIntExtra("total", 250000);

        int total = subtotal + shipping + serviceFee - discount;

        tvSubtotal.setText("Rp" + subtotal);
        tvShipping.setText("Rp" + shipping);
        tvServiceFee.setText("Rp" + serviceFee);
        tvDiscount.setText("-Rp" + discount);
        tvTotal.setText("Rp" + total);

        // ===== TOMBOL BAYAR =====
        btnPay.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentActivity.this, PaymentSuccessActivity.class);
            intent.putExtra("total", total);
            startActivity(intent);
            finish();
        });

        // ===== NAVBAR =====
        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(PaymentActivity.this, ProdukActivity.class));
            finish();
        });

        btnCart.setOnClickListener(v -> {
            startActivity(new Intent(PaymentActivity.this, CartActivity.class));
            finish();
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(PaymentActivity.this, ProfileActivity.class));
        });
    }
}
