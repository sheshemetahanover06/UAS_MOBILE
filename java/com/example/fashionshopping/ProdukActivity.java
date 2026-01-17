package com.example.fashionshopping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ProdukActivity extends BaseActivity {

    // Button Tambah Produk
    Button btnAdd1, btnAdd2, btnAdd3, btnAdd4;

    // Navbar Button
    ImageView btnHome, btnCart, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produk);

        // ===== BUTTON TAMBAH =====
        btnAdd1 = findViewById(R.id.btnAddToCart1);
        btnAdd2 = findViewById(R.id.btnAddToCart2);
        btnAdd3 = findViewById(R.id.btnAddToCart3);
        btnAdd4 = findViewById(R.id.btnAddToCart4);

        // ===== NAVBAR (DARI INCLUDE) =====
        btnHome = findViewById(R.id.btnHome);
        btnCart = findViewById(R.id.btnCart);
        btnProfile = findViewById(R.id.btnProfile);

        // ===== KLIK TAMBAH → DETAIL PRODUK =====
        btnAdd1.setOnClickListener(v ->
                openDetail("One Set Coklat Putih", "Rp. 100.000", R.drawable.coklat_putih)
        );

        btnAdd2.setOnClickListener(v ->
                openDetail("One Set Hitam Putih", "Rp. 250.000", R.drawable.hitam_putih)
        );

        btnAdd3.setOnClickListener(v ->
                openDetail("One Set Coklat Hitam", "Rp. 150.000", R.drawable.coklat_hitam)
        );

        btnAdd4.setOnClickListener(v ->
                openDetail("Dress Biru Putih", "Rp. 300.000", R.drawable.dress)
        );

        // ===== NAVBAR ACTION =====
        btnHome.setOnClickListener(v -> {
            // Tetap di halaman produk (MainActivity)
        });

        btnCart.setOnClickListener(v -> {
            startActivity(new Intent(ProdukActivity.this, CartActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(ProdukActivity.this, ProfileActivity.class));
        });
    }

    // ===== BUKA DETAIL =====
    private void openDetail(String nama, String harga, int gambar) {
        Intent intent = new Intent(ProdukActivity.this, ProductDetailActivity.class);
        intent.putExtra("nama", nama);
        intent.putExtra("harga", harga);
        intent.putExtra("gambar", gambar);
        startActivity(intent);
    }
}
