package com.example.fashionshopping;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends BaseActivity {

    private ImageView productDetailImage;
    private TextView productDetailName;
    private TextView productDetailPrice;
    private TextView productDetailDescription;
    private Button btnAddToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        initViews();
        setProductData();
        setupListeners();
    }

    private void initViews() {
        productDetailImage = findViewById(R.id.productDetailImage);
        productDetailName = findViewById(R.id.productDetailName);
        productDetailPrice = findViewById(R.id.productDetailPrice);
        productDetailDescription = findViewById(R.id.productDetailDescription);
        btnAddToCart = findViewById(R.id.btnAddToCart);
    }

    /**
     * DATA DIAMBIL LANGSUNG DARI strings.xml
     * TIDAK ADA HARDCODE
     */
    private void setProductData() {
        productDetailImage.setImageResource(R.drawable.dress);

        productDetailName.setText(R.string.product_name_sample);
        productDetailPrice.setText(R.string.product_price_sample);
        productDetailDescription.setText(R.string.product_description);
    }

    private void setupListeners() {
        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(
                        ProductDetailActivity.this,
                        getString(R.string.product_name_sample) + " ditambahkan ke keranjang",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
