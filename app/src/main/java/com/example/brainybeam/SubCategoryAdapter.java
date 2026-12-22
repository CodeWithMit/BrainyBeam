package com.example.brainybeam;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubCategoryAdapter extends RecyclerView.Adapter<SubCategoryAdapter.ViewHolder> {
    Context context;
    ArrayList<SubCategory> subCategories;
//    private int[] idArray;
//    private String[] nameArray;
//    private int[] imageArray;
//    public SubCategoryAdapter(Context context,int[]idArray, String[] nameArray, int[] imageArray){
//        this.idArray=idArray;
//        this.nameArray=nameArray;
//        this.imageArray=imageArray;
//        this.context=context;
//    }


public SubCategoryAdapter(Context context, ArrayList<SubCategory> subCategories){
    this.subCategories=subCategories;
    this.context=context;
}
    @NonNull
    @Override
    public SubCategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_sub_category, parent,false);
        return new SubCategoryAdapter.ViewHolder(view);
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView textView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image=itemView.findViewById(R.id.item_sub_category_Image);
            textView=itemView.findViewById(R.id.item_sub_category_name);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull SubCategoryAdapter.ViewHolder holder, int position) {
        holder.image.setImageResource(subCategories.get(position).getSUB_CATEGORY_IMAGE());
        holder.textView.setText(subCategories.get(position).getSUB_CATEGORY_NAME());
        holder.itemView.setOnClickListener(v -> {
            Intent intent=new Intent(context,ProductActivity.class);
            intent.putExtra("SUB_CATEGORY_ID",subCategories.get(position).getSUB_CATEGORY_ID());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return subCategories.size();
    }
}
