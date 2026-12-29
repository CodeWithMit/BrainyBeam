package com.example.brainybeam;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.widget.Button;
import android.widget.ImageView;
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
    private  ImageView ivwishlist;
    private boolean IsWishlist=false;
    SQLiteDatabase db;
    SharedPreferences sharedPreferences;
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
        db = openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        db.execSQL(ConstantName.CREATE_TABLE_QUERY);
        db.execSQL("CREATE TABLE IF NOT EXISTS WISHLIST(WISHLIST_ID INTEGER PRIMARY KEY AUTOINCREMENT,PRODUCT_ID INTEGER NOT NULL,USER_ID INTEGER NOT NULL)");
        sharedPreferences= getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);

        ivwishlist=findViewById(R.id.productwishlist);
        ivProductImage=findViewById(R.id.productDetailImage);
        tvProductName=findViewById(R.id.productDetailName);
        tvProductDiscountPrice=findViewById(R.id.productDetailDiscountPrice);
        tvProductOriginalPrice=findViewById(R.id.productDetailOriginalPrice);
        tvProductDesc=findViewById(R.id.productDetailDesc);
        btnAddToCart=findViewById(R.id.btnAddToCart);
        btnBuyNow=findViewById(R.id.btnBuyNow);

        int userID=sharedPreferences.getInt(ConstantName.COLUMN_ID,-1);
        Intent intent=getIntent();
        int productID=intent.getIntExtra("product_id",0);
        String productName;
        String productDesc;
        int productImage;
        int productDiscountPrice;
        int productOriginalPrice;

        try (Cursor FindWishlistcursor = db.rawQuery("SELECT 1 FROM WISHLIST WHERE PRODUCT_ID=? AND USER_ID=?", new String[]{String.valueOf(productID), String.valueOf(userID)})) {
            if (FindWishlistcursor.getCount() > 0) {
                IsWishlist = true;
                ivwishlist.setImageResource(R.drawable.wishlist_fill);
            }
        }
        Cursor ProductCursor = db.rawQuery("SELECT * FROM PRODUCT WHERE PRODUCT_ID=? LIMIT 1", new String[]{String.valueOf(productID)});
        if (ProductCursor.getCount() > 0){
            ProductCursor.moveToFirst();
            productName=ProductCursor.getString(1);
            productDesc=ProductCursor.getString(3);
            productImage=ProductCursor.getInt(2);
            productDiscountPrice=ProductCursor.getInt(5);
            productOriginalPrice=ProductCursor.getInt(4);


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

        }


        ivwishlist.setOnClickListener(v -> {
            if (IsWishlist){
                db.delete("WISHLIST", "PRODUCT_ID=? AND USER_ID=?",new String[]{String.valueOf(productID), String.valueOf(userID)});
                Toast.makeText(ProductDetailActivity.this, "Removed From Wishlist", Toast.LENGTH_SHORT).show();
                IsWishlist=false;
                ivwishlist.setImageResource(R.drawable.wishlist_empty);
            }else {
                ContentValues contentValues=new ContentValues();
                contentValues.put("PRODUCT_ID",productID);
                contentValues.put("USER_ID",userID);
                db.insert("WISHLIST", null, contentValues);
                Toast.makeText(ProductDetailActivity.this, "Added To Wishlist!", Toast.LENGTH_SHORT).show();
                IsWishlist=true;
                ivwishlist.setImageResource(R.drawable.wishlist_fill);
            }

        });

        btnAddToCart.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this ,"Product added to cart", Toast.LENGTH_SHORT).show()
        );

        btnBuyNow.setOnClickListener(v ->
                Toast.makeText(ProductDetailActivity.this, "Buying Product"  ,Toast.LENGTH_SHORT).show()
        );
    }


}