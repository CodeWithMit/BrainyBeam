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
        defaultProducts.add(new Product("Demoon",R.drawable.demoon,"DEEMOON Men's Premium Cotton Blend Printed Checkered Shirt",2499,499,4));
        defaultProducts.add(new Product("Raymond",R.drawable.raymond,"Raymond Men Slim Fit Dobby Pattern Pure Cotton Semi Cutaway Collar Full Sleeve Formal Shirt",2099,839,4));
        defaultProducts.add(new Product("Levis",R.drawable.levi,"Levis Men's Slim Fit Shirt",2499,1509,4));
        defaultProducts.add(new Product("KOTTY", R.drawable.kotty,"KOTTY Mens Regular Fit|Classic Design with Stylish Look |Day Comfort|Mide Rise Strachable Jeans" ,1999 ,499 , 5));
        defaultProducts.add(new Product("Ben Martin", R.drawable.benmartin," Smart Fit Stretchable Jeans || Mid-Rise Denim Pants with Whisker Wash || Premium Casual Wear Jean for Men || 5 Pocket Jean" ,2999 ,924 , 5));
        defaultProducts.add(new Product("Peter England", R.drawable.peterengland,"Peter England Tapered Fit Mid Rise Classic Tape Stretchable Twill Jeans" ,1999 ,999 , 5));
        defaultProducts.add(new Product("Roadster", R.drawable.roadster,"Roadster Men's Regular Fit Cotton T-Shirt", 999, 499, 6));
        defaultProducts.add(new Product("Puma", R.drawable.puma,"Puma Men's Solid Regular Fit Sports T-Shirt", 1499, 899, 6));
        defaultProducts.add(new Product("Nike", R.drawable.nike,"Nike Men's Dri-FIT Sports T-Shirt", 1999, 1299, 6));
        defaultProducts.add(new Product("Adidas", R.drawable.adidas,"Adidas Men's Essentials Logo T-Shirt", 1799, 999, 6));
        defaultProducts.add(new Product("HRX", R.drawable.hrx,"HRX Men's Printed Regular Fit T-Shirt", 1299, 699, 6));
        defaultProducts.add(new Product("The Alchemist", R.drawable.alchemist,"The Alchemist - A Novel by Paulo Coelho", 399, 249, 7));
        defaultProducts.add(new Product("The Great Gatsby", R.drawable.gatsby,"The Great Gatsby - Classic Fiction Novel", 499, 299, 7));
        defaultProducts.add(new Product("Harry Potter", R.drawable.harrypotter,"Harry Potter and the Philosopher's Stone", 599, 399, 7));
        defaultProducts.add(new Product("The Silent Patient", R.drawable.silentpatient,"The Silent Patient - Psychological Thriller", 499, 299, 7));
        defaultProducts.add(new Product("The Kite Runner", R.drawable.kiterunner,"The Kite Runner - Novel by Khaled Hosseini", 499, 349, 7));
        defaultProducts.add(new Product("IT", R.drawable.it_book,"IT - Horror Novel by Stephen King", 699, 499, 8));
        defaultProducts.add(new Product("Dracula", R.drawable.dracula,"Dracula - Classic Horror Novel", 399, 249, 8));
        defaultProducts.add(new Product("Frankenstein", R.drawable.frankenstein,"Frankenstein - Classic Gothic Horror", 399, 249, 8));
        defaultProducts.add(new Product("The Shining", R.drawable.shining,"The Shining - Horror Novel by Stephen King", 599, 399, 8));
        defaultProducts.add(new Product("The Exorcist", R.drawable.exorcist,"The Exorcist - Horror Fiction Novel", 499, 349, 8));
        defaultProducts.add(new Product("Wings of Fire", R.drawable.wingsoffire,"Wings of Fire - Autobiography of Dr. APJ Abdul Kalam", 399, 249, 9));
        defaultProducts.add(new Product("Atomic Habits", R.drawable.atomichabits,"Atomic Habits - An Easy and Proven Way to Build Good Habits", 599, 399, 9));
        defaultProducts.add(new Product("Rich Dad Poor Dad", R.drawable.richdad,"Rich Dad Poor Dad - Personal Finance Book", 499, 299, 9));
        defaultProducts.add(new Product("The Power of Habit", R.drawable.powerofhabit,"The Power of Habit - Why We Do What We Do", 499, 349, 9));
        defaultProducts.add(new Product("Ikigai", R.drawable.ikigai,"Ikigai - The Japanese Secret to a Long and Happy Life", 399, 249, 9));
        defaultProducts.add(new Product("Boat Airdopes 141", R.drawable.boat_141,
                "boAt Airdopes 141 Bluetooth Truly Wireless Earbuds with 42H Playtime",
                2990, 999, 1));

        defaultProducts.add(new Product("Noise Buds VS104", R.drawable.noise_vs104,
                "Noise Buds VS104 Truly Wireless Earbuds with 30H Playtime",
                2499, 1199, 1));

        defaultProducts.add(new Product("Realme Buds T300", R.drawable.realme_t300,
                "Realme Buds T300 Wireless Earbuds with Active Noise Cancellation",
                3999, 2299, 1));

        defaultProducts.add(new Product("OnePlus Nord Buds 3", R.drawable.nord_buds3,
                "OnePlus Nord Buds 3 with Deep Bass and Noise Cancellation",
                2999, 1799, 1));

        defaultProducts.add(new Product("JBL Wave Buds", R.drawable.jbl_wave,
                "JBL Wave Buds True Wireless Earbuds with Deep Bass Sound",
                4999, 2999, 1));
        defaultProducts.add(new Product("Boat Rockerz 450", R.drawable.boat_rockerz450,
                "boAt Rockerz 450 Bluetooth Wireless Headphones",
                3990, 1499, 2));

        defaultProducts.add(new Product("JBL Tune 510BT", R.drawable.jbl_510bt,
                "JBL Tune 510BT Wireless On-Ear Headphones",
                4999, 2999, 2));

        defaultProducts.add(new Product("Sony WH-CH520", R.drawable.sony_ch520,
                "Sony WH-CH520 Wireless Bluetooth Headphones",
                5990, 3999, 2));

        defaultProducts.add(new Product("Noise Two", R.drawable.noise_two,
                "Noise Two Wireless Over-Ear Headphones",
                4999, 1999, 2));

        defaultProducts.add(new Product("Zebronics Duke", R.drawable.zebronics_duke,
                "Zebronics Duke Wireless Bluetooth Headphones",
                2999, 1299, 2));
        defaultProducts.add(new Product("Samsung Galaxy M15", R.drawable.samsung_m15,
                "Samsung Galaxy M15 5G Smartphone with AMOLED Display",
                16999, 12499, 3));

        defaultProducts.add(new Product("iPhone 15", R.drawable.iphone15,
                "Apple iPhone 15 Smartphone with Dynamic Island",
                69900, 54999, 3));

        defaultProducts.add(new Product("Vivo T3x", R.drawable.vivo_t3x,
                "Vivo T3x 5G Smartphone with Snapdragon Processor",
                17999, 13999, 3));

        defaultProducts.add(new Product("Realme Narzo 70", R.drawable.realme_narzo70,
                "Realme Narzo 70 5G Smartphone with AMOLED Display",
                17999, 13999, 3));

        defaultProducts.add(new Product("Motorola G85", R.drawable.moto_g85,
                "Motorola G85 5G Smartphone with pOLED Display",
                19999, 15999, 3));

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