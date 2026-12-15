package com.example.brainybeam;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
        Intent intent =getIntent();
        int id = intent.getIntExtra("CategoryID", 0);
        int count = 0;

        for (int i = 0; i < categoryIdArray.length; i++) {
            if (categoryIdArray[i] == id) {
                count++;
            }
        }
        if (count == 0) {
            finish();
        }
        int[] NewArrayId=new int[count];
        String[] NewArrayName=new String[count];
        int[] NewArrayImage=new int[count];

        int Index=0;
        for (int i=0; i<categoryIdArray.length; i++){
            if (categoryIdArray[i] == id){
                NewArrayId[Index]=subcategoryIdArray[i];
                NewArrayName[Index]=subcategoryNameArray[i];
                NewArrayImage[Index]=subcategoryImageArray[i];
                Index++;
            }
        }
        recyclerView=findViewById(R.id.SubCategory_RecyclerView);
         recyclerView.setLayoutManager(new LinearLayoutManager(this));
         SubCategoryAdapter adapter=new SubCategoryAdapter(this, NewArrayId, NewArrayName,NewArrayImage);
        recyclerView.setAdapter(adapter);


    }
}