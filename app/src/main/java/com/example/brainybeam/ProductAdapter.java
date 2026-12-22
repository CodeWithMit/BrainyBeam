package com.example.brainybeam;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    ArrayList<Product> products;
    Context context;
    public ProductAdapter(Context context, ArrayList<Product> products) {
        this.products = products;
        this.context = context;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_product, parent,false);
        return new ViewHolder(view);
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView Product_name;
        TextView Product_desc;
        ImageView Product_Image;
        TextView Product_Original_Price;
        TextView Product_Discount_Price;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            Product_name=itemView.findViewById(R.id.item_Product_name);
            Product_desc=itemView.findViewById(R.id.item_Product_Desc);
            Product_Image=itemView.findViewById(R.id.item_Product_Image);
            Product_Original_Price=itemView.findViewById(R.id.item_Product_Original_Price);
            Product_Discount_Price=itemView.findViewById(R.id.item_Product_Discount_Price);
        }
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolder holder, int position) {
        holder.Product_name.setText(products.get(position).getProduct_name());
        holder.Product_desc.setText(products.get(position).getProduct_desc());
        holder.Product_Original_Price.append(String.valueOf(products.get(position).getOriginalPrice()));
        holder.Product_Original_Price.setPaintFlags(holder.Product_Original_Price.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        holder.Product_Discount_Price.append(String.valueOf(products.get(position).getDiscountPrice()));
        holder.Product_Image.setImageResource(products.get(position).getProduct_image());
    }
    @Override
    public int getItemCount() {
        return products.size();
    }
}
