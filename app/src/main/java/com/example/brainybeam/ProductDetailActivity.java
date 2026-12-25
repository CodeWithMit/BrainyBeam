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
        Intent intent=getIntent();
        int productID=intent.getIntExtra("product_id",0);
        String productName=intent.getStringExtra("product_name");
        String productDesc=intent.getStringExtra("product_desc");
        int productImage=intent.getIntExtra("product_image",R.drawable.app_drawer);
        int productDiscountPrice=intent.getIntExtra("product_discount_price",0);
        int productOriginalPrice=intent.getIntExtra("product_original_price",0);
        tvProductName.setText(productName);
        tvProductDesc.setText(productDesc);
        ivProductImage.setImageResource(productImage);
        tvProductDiscountPrice.setText("₹ " + productDiscountPrice);
        String originalPriceText = "M.R.P: ₹" + productOriginalPrice;
        SpannableString spannable = new SpannableString(originalPriceText);
        spannable.setSpan(
                new StrikethroughSpan(),
                8,
                originalPriceText.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        tvProductOriginalPrice.setText(spannable);

        btnAddToCart.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this, productName + " added to cart", Toast.LENGTH_SHORT).show()
        );

        btnBuyNow.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this, "Buying " + productName, Toast.LENGTH_SHORT).show()
        );
    }


}