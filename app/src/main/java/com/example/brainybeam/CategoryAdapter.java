package com.example.brainybeam;

import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;

import java.util.ArrayList;

public class CategoryAdapter extends Adapter<CategoryAdapter.ViewHolder> {
    Context context;
//    private int[] idArray;
//    private String[] nameArray;
//    private int[] imageArray;

//    public CategoryAdapter(Context context, int[] idArray, String[] nameArray, int[] imageArray) {
//            this.idArray=idArray;
//            this.nameArray=nameArray;
//            this.imageArray=imageArray;
//            this.context=context;
//    }
    ArrayList<CategoryModel> categories;
public CategoryAdapter(Context context, ArrayList<CategoryModel> categories) {
    this.categories=categories;
    this.context=context;
}

    @NonNull
    @Override
    public CategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_category, parent,false);
        return new ViewHolder(view);
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView textView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image=itemView.findViewById(R.id.item_category_Image);
            textView=itemView.findViewById(R.id.item_category_name);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryAdapter.ViewHolder holder, int position) {
        holder.image.setImageResource(categories.get(position).getImage());
        holder.textView.setText(categories.get(position).getName());

        holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, SubCategoryActivity.class);
                intent.putExtra("CategoryID", categories.get(position).getId());
                context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return categories.size();
    }


}