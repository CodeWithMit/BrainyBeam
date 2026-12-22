package com.example.brainybeam;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView ivProductImage;
    private TextView tvProductName;
    private TextView tvProductDiscountPrice;
    private TextView tvProductOriginalPrice;
    private TextView tvProductDesc;

    private Button btnAddToCart;
    private Button btnBuyNow;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_product_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ivProductImage=findViewById(R.id.productDetailImage);
        tvProductName=findViewById(R.id.productDetailName);
        tvProductDiscountPrice=findViewById(R.id.productDetailDiscountPrice);
        tvProductOriginalPrice=findViewById(R.id.productDetailOriginalPrice);
        tvProductDesc=findViewById(R.id.productDetailDesc);
        btnAddToCart=findViewById(R.id.btnAddToCart);
        btnBuyNow=findViewById(R.id.btnBuyNow);
     Product product= getProductFromIntent();
        if (product != null) {
            displayProductDetails(product);
        } else {
            Toast.makeText(this, "Product details unavailable", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
    private Product getProductFromIntent() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("product")) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                return intent.getParcelableExtra("product", Product.class);
            } else {
                return intent.getParcelableExtra("product");
            }
        }
        return null;
    }
    private void displayProductDetails(Product product) {
        tvProductName.setText(product.getProduct_name());
        tvProductDesc.setText(product.getProduct_desc());
        ivProductImage.setImageResource(product.getProduct_image());
        tvProductDiscountPrice.setText("₹" + product.getDiscountPrice());
        String originalPriceText = "M.R.P: ₹" + product.getOriginalPrice();
        SpannableString spannable = new SpannableString(originalPriceText);
        spannable.setSpan(
                new StrikethroughSpan(),
                0,
                originalPriceText.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        tvProductOriginalPrice.setText(spannable);

        btnAddToCart.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this, product.getProduct_name() + " added to cart", Toast.LENGTH_SHORT).show()
        );

        btnBuyNow.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this, "Buying " + product.getProduct_name(), Toast.LENGTH_SHORT).show()
        );
    }
}