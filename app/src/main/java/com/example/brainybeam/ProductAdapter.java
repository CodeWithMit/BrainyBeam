package com.example.brainybeam;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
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
        Product currentProduct = products.get(position);

        holder.Product_name.setText(currentProduct.getProduct_name());
        holder.Product_desc.setText(currentProduct.getProduct_desc());
        holder.Product_Image.setImageResource(currentProduct.getProduct_image());

// Apply SpannableString only on the original price
        String originalPriceText = "₹" + currentProduct.getOriginalPrice();
        SpannableString spannable = new SpannableString(originalPriceText);
        spannable.setSpan(
                new StrikethroughSpan(),
                0,
                originalPriceText.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        holder.Product_Original_Price.setText(spannable);
        holder.Product_Discount_Price.setText("₹" + currentProduct.getDiscountPrice());
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailActivity.class);
            intent.putExtra("product_id",currentProduct.getProduct_id());
            intent.putExtra("product_name",currentProduct.getProduct_name());
            intent.putExtra("product_desc",currentProduct.getProduct_desc());
            intent.putExtra("product_image",currentProduct.getProduct_image());
            intent.putExtra("product_original_price",currentProduct.getOriginalPrice());
            intent.putExtra("product_discount_price",currentProduct.getDiscountPrice());
            context.startActivity(intent);
        });

    }
    @Override
    public int getItemCount() {
        return products.size();
    }
}
