package com.example.fashionshopping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends BaseActivity {

    // Quantity
    Button btnIncrease, btnDecrease;
    TextView tvQuantity, tvTotalPrice;

    // Checkout
    Button btnCheckout;

    // Navbar
    ImageView btnHome, btnCart, btnProfile;

    int quantity = 1;
    int pricePerItem = 250000; // harga 1 produk

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // ===== INIT VIEW =====
        btnIncrease = findViewById(R.id.btnIncrease);
        btnDecrease = findViewById(R.id.btnDecrease);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnAddToCart);

        // Navbar
        btnHome = findViewById(R.id.btnHome);
        btnCart = findViewById(R.id.btnCart);
        btnProfile = findViewById(R.id.btnProfile);

        // Set awal
        updateTotal();

        // ===== TAMBAH JUMLAH =====
        btnIncrease.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
            updateTotal();
        });

        // ===== KURANGI JUMLAH =====
        btnDecrease.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
                updateTotal();
            }
        });

        // ===== CHECKOUT =====
        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, PaymentActivity.class);
            intent.putExtra("total", pricePerItem * quantity);
            startActivity(intent);
        });

        // ===== NAVBAR =====
        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(CartActivity.this, MainActivity.class));
            finish();
        });

        btnCart.setOnClickListener(v -> {
            // Sudah di Cart, tidak perlu pindah
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(CartActivity.this, ProfileActivity.class));
        });
    }

    // ===== HITUNG TOTAL =====
    private void updateTotal() {
        int total = pricePerItem * quantity;
        tvTotalPrice.setText("Rp. " + total);
    }
}
