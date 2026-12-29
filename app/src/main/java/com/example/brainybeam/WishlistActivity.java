package com.example.brainybeam;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class WishlistActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    SQLiteDatabase db;
    SharedPreferences sharedPreferences;
    ArrayList<Product> wishlistArrayList;
    LinearLayout emptyWishlistLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_whishlist);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        wishlistArrayList=new ArrayList<>();
        db = openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        db.execSQL(ConstantName.CREATE_TABLE_QUERY);
        db.execSQL("CREATE TABLE IF NOT EXISTS WISHLIST(WISHLIST_ID INTEGER PRIMARY KEY AUTOINCREMENT,PRODUCT_ID INTEGER NOT NULL,USER_ID INTEGER NOT NULL)");
        sharedPreferences= getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
        int userId = sharedPreferences.getInt(ConstantName.COLUMN_ID, -1);
        try (Cursor fetchProduct = db.rawQuery("SELECT p.* FROM PRODUCT p INNER JOIN WISHLIST w ON p.PRODUCT_ID = w.PRODUCT_ID WHERE w.USER_ID = ? ORDER BY w.WISHLIST_ID DESC",new String[]{String.valueOf(userId)} )) {
            if (fetchProduct.getCount()>0){
                while (fetchProduct.moveToNext()){
                    Product product=new Product();
                    product.setProduct_id(fetchProduct.getInt(0));
                    product.setProduct_name(fetchProduct.getString(1));
                    product.setProduct_image(fetchProduct.getInt(2));
                    product.setProduct_desc(fetchProduct.getString(3));
                    product.setOriginalPrice(fetchProduct.getInt(4));
                    product.setDiscountPrice(fetchProduct.getInt(5));
                    wishlistArrayList.add(product);
                }
            }
        }
        emptyWishlistLayout=findViewById(R.id.emptyWishlistLayout);

        recyclerView=findViewById(R.id.wishlist_RecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new WishlistAdapter(this,wishlistArrayList));
        if (wishlistArrayList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyWishlistLayout.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyWishlistLayout.setVisibility(View.GONE);

            WishlistAdapter adapter = new WishlistAdapter(this, wishlistArrayList);
            recyclerView.setAdapter(adapter);
        }
    }

}