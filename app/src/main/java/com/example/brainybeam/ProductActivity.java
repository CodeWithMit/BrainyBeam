package com.example.brainybeam;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {

    ArrayList<Product> defaultProducts = new ArrayList<>();
    ArrayList<Product> products;
    SQLiteDatabase db;
    RecyclerView recyclerView;

    private void initDefaultProducts() {
        defaultProducts.add(new Product("Noise Aura", R.drawable.noiseaura, "Noise Aura Prod Description", 1000, 800, 1));
        defaultProducts.add(new Product("Boat 120", R.drawable.boat120, "Boat 120 Prod Description", 2000, 1800, 1));
        defaultProducts.add(new Product("Airpodes Pro", R.drawable.airpodspro2, "Airpodes Pro Prod Description", 3000, 2800, 1));
        defaultProducts.add(new Product("One Plus", R.drawable.oneplus, "One Plus Prod Description", 4000, 3800, 3));
        defaultProducts.add(new Product("Redmi", R.drawable.redmi, "Redmi Prod Description", 5000, 4800, 3));
        defaultProducts.add(new Product("Sony", R.drawable.sony, "Sony Prod Description", 6000, 5800, 3));
        defaultProducts.add(new Product("Noise Headphone", R.drawable.noise, "Noise Headphone Prod Description", 7000, 6800, 2));
        defaultProducts.add(new Product("Airpodes Max", R.drawable.airpods_max, "Airpodes Max Prod Description", 8000, 7800, 2));
        defaultProducts.add(new Product("Sony Headphone", R.drawable.sony_headphones, "Sony Headphone Prod Description", 9000, 8800, 2));

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_product);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        db.execSQL(ConstantName.CREATE_TABLE_QUERY);
        products = new ArrayList<>();
        initDefaultProducts();

        db.execSQL("CREATE TABLE IF NOT EXISTS PRODUCT(PRODUCT_ID INTEGER PRIMARY KEY AUTOINCREMENT,PRODUCT_NAME VARCHAR(20),PRODUCT_IMAGE VARCHAR(100),PRODUCT_DESC VARCHAR(100),ORIGINAL_PRICE INTEGER,DISCOUNT_PRICE INTEGER,SUB_CATEGORY_ID INTEGER)");
        for (Product product : defaultProducts) {
            String checkProduct = "SELECT * FROM PRODUCT WHERE PRODUCT_NAME ='" + product.getProduct_name() + "'";
            Cursor checkProductCursor = db.rawQuery(checkProduct, null);
            if (checkProductCursor.getCount() == 0) {
                ContentValues values = new ContentValues();
                values.put("PRODUCT_NAME", product.getProduct_name());
                values.put("PRODUCT_IMAGE", product.getProduct_image());
                values.put("PRODUCT_DESC", product.getProduct_desc());
                values.put("ORIGINAL_PRICE", product.getOriginalPrice());
                values.put("DISCOUNT_PRICE", product.getDiscountPrice());
                values.put("SUB_CATEGORY_ID", product.getSubcategory_id());
                db.insert("PRODUCT", null, values);
            }
            checkProductCursor.close();
        }
        Intent intent=getIntent();
        int SUB_CATEGORY_ID=intent.getIntExtra("SUB_CATEGORY_ID",0);
        Cursor fetchProduct=db.rawQuery("SELECT * FROM PRODUCT WHERE SUB_CATEGORY_ID="+SUB_CATEGORY_ID,null);
        if (fetchProduct.getCount()>0){
            while (fetchProduct.moveToNext()){
                Product product=new Product();
                product.setProduct_id(fetchProduct.getInt(0));
                product.setProduct_name(fetchProduct.getString(1));
                product.setProduct_image(fetchProduct.getInt(2));
                product.setProduct_desc(fetchProduct.getString(3));
                product.setOriginalPrice(fetchProduct.getInt(4));
                product.setDiscountPrice(fetchProduct.getInt(5));
                products.add(product);
            }
        }
        fetchProduct.close();
        db.close();
        recyclerView=findViewById(R.id.Product_RecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ProductAdapter adapter=new ProductAdapter(this,products);
        recyclerView.setAdapter(adapter);

    }
}