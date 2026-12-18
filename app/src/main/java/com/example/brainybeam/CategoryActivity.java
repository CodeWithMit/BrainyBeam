package com.example.brainybeam;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.google.android.material.carousel.CarouselLayoutManager;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    int[] idArray={1,2,3};
    String[] nameArray={"Electronics","Cloths","Books"};
   int[] imageArray={R.drawable.electronics,R.drawable.clothes,R.drawable.books};
   SQLiteDatabase db;

   ArrayList<CategoryModel> categories;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_category);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db= openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        db.execSQL(ConstantName.CREATE_TABLE_QUERY);

        String CategoryTable="CREATE TABLE IF NOT EXISTS CATEGORY(CATEGORYID INTEGER PRIMARY KEY AUTOINCREMENT,CATEGORYNAME VARCHAR(30),CATEGORYIMAGE VARCHAR(100))";
        db.execSQL(CategoryTable);

        for (int i=0;i<idArray.length;i++){
            String checkCategory="SELECT * FROM CATEGORY WHERE CATEGORYNAME ='"+nameArray[i]+"'";
            Cursor checkCategorycursor=db.rawQuery(checkCategory, null);
            if (checkCategorycursor.getCount()==0){
                String InsertCategory="INSERT INTO CATEGORY(CATEGORYID,CATEGORYNAME,CATEGORYIMAGE) VALUES("+idArray[i]+",'"+nameArray[i]+"','"+imageArray[i]+"')";
                db.execSQL(InsertCategory);
            }
        }

        categories=new ArrayList<>();
        String fetchCategoory="SELECT * FROM CATEGORY";
        Cursor cursor=db.rawQuery(fetchCategoory, null);
            if (cursor.getCount()>0){
                while (cursor.moveToNext()){
                    CategoryModel category=new CategoryModel();
                    category.setId(cursor.getInt(0));
                    category.setName(cursor.getString(1));
                    category.setImage(cursor.getInt(2));
                    categories.add(category);
                }
            }
        recyclerView=findViewById(R.id.Category_RecyclerView);
//        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
       recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));
        CategoryAdapter adapter=new CategoryAdapter(CategoryActivity.this,categories);
        recyclerView.setAdapter(adapter);

    }
}