package com.example.brainybeam;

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

public class SubCategoryActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    int[] subcategoryIdArray = {1,2,3,4,5,6,7,8,9};
    int[] categoryIdArray = {1,1,1,2,2,2,3,3,3};
    String[] subcategoryNameArray = {"Earbuds", "Headphones", "Mobile Phone",
            "Shirts", "Jeans", "T-shirts",
            "Fiction", "Horror", "Novel"};
    int[] subcategoryImageArray = {R.drawable.earbuds, R.drawable.headphone, R.drawable.mobile,
            R.drawable.shirt, R.drawable.jeans, R.drawable.thsirt,
            R.drawable.fiction, R.drawable.horror, R.drawable.novel};

    ArrayList<SubCategory> subCategories;
    SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_sub_category);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db= openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        db.execSQL(ConstantName.CREATE_TABLE_QUERY);

        subCategories=new ArrayList<>();
        db.execSQL("CREATE TABLE IF NOT EXISTS  SUBCATEGORY(SUB_CATEGORY_ID INTEGER PRIMARY KEY AUTOINCREMENT,SUB_CATEGORY_NAME VARCHAR(20),SUB_CATEGORY_IMAGE VARCHAR(100),CATEGORY_ID INTEGER)");

        for (int i=0;i<subcategoryIdArray.length;i++){
            String checkSubCategory="SELECT * FROM SUBCATEGORY WHERE SUB_CATEGORY_NAME ='"+subcategoryNameArray[i]+"'";
            Cursor checkSubCategorycursor=db.rawQuery(checkSubCategory, null);
            if (checkSubCategorycursor.getCount()==0){
                String InsertSubCategory="INSERT INTO SUBCATEGORY(SUB_CATEGORY_ID,SUB_CATEGORY_NAME,SUB_CATEGORY_IMAGE,CATEGORY_ID) VALUES("+subcategoryIdArray[i]+",'"+subcategoryNameArray[i]+"','"+subcategoryImageArray[i]+"',"+categoryIdArray[i]+")";
                db.execSQL(InsertSubCategory);
            }
        }
        Intent intent =getIntent();
        int id = intent.getIntExtra("CategoryID", 0);
        Cursor fetchSubCategoory=db.rawQuery("SELECT * FROM SUBCATEGORY WHERE CATEGORY_ID = ?", new String[]{String.valueOf(id)});
        if (fetchSubCategoory.getCount()>0){
            while(fetchSubCategoory.moveToNext()){
                SubCategory subCategory=new SubCategory();
                subCategory.setSUB_CATEGORY_ID(fetchSubCategoory.getInt(0));
                subCategory.setSUB_CATEGORY_NAME(fetchSubCategoory.getString(1));
                subCategory.setSUB_CATEGORY_IMAGE(fetchSubCategoory.getInt(2));
                subCategory.setCATEGORY_ID(fetchSubCategoory.getInt(3));
                subCategories.add(subCategory);
            }

        }



//        int count = 0;
//
//        for (int i = 0; i < categoryIdArray.length; i++) {
//            if (categoryIdArray[i] == id) {
//                count++;
//            }
//        }
//        if (count == 0) {
//            finish();
//        }
//        int[] NewArrayId=new int[count];
//        String[] NewArrayName=new String[count];
//        int[] NewArrayImage=new int[count];
//
//        int Index=0;
//        for (int i=0; i<categoryIdArray.length; i++){
//            if (categoryIdArray[i] == id){
//                NewArrayId[Index]=subcategoryIdArray[i];
//                NewArrayName[Index]=subcategoryNameArray[i];
//                NewArrayImage[Index]=subcategoryImageArray[i];
//                Index++;
//            }
//        }

        recyclerView=findViewById(R.id.SubCategory_RecyclerView);
         recyclerView.setLayoutManager(new LinearLayoutManager(this));
         SubCategoryAdapter adapter=new SubCategoryAdapter(this,subCategories);
        recyclerView.setAdapter(adapter);


    }
}