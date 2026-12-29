package com.example.brainybeam;

import static android.content.Context.MODE_PRIVATE;
import static com.example.brainybeam.WishlistAdapter.*;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

public class WishlistAdapter extends RecyclerView.Adapter<WishlistAdapter.ViewHolder> {
    private Context context;
    private ArrayList<Product> wishlistArrayList;
    SQLiteDatabase db;
    SharedPreferences sharedPreferences;
    public WishlistAdapter(Context context, ArrayList<Product> wishlistArrayList) {
        this.context=context;
        this.wishlistArrayList=wishlistArrayList;
    }

    @NonNull
    @Override
    public WishlistAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_wishlist, parent,false);
        return new WishlistAdapter.ViewHolder(view);
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView Product_name;
        TextView Product_desc;
        ImageView Product_Image;
        TextView Product_Original_Price;
        TextView Product_Discount_Price;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            Product_name=itemView.findViewById(R.id.item_Wish_Product_name);
            Product_desc=itemView.findViewById(R.id.item_Wish_Product_Desc);
            Product_Image=itemView.findViewById(R.id.item_Wish_Product_Image);
            Product_Original_Price=itemView.findViewById(R.id.item_Wish_Product_Original_Price);
            Product_Discount_Price=itemView.findViewById(R.id.item_Wish_Product_Discount_Price);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull WishlistAdapter.ViewHolder holder, int position) {
        Product currentProduct = wishlistArrayList.get(position);
        holder.Product_name.setText(currentProduct.getProduct_name());
        holder.Product_desc.setText(currentProduct.getProduct_desc());
        holder.Product_Image.setImageResource(currentProduct.getProduct_image());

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
            context.startActivity(intent);
        });
        holder.itemView.setOnLongClickListener(v ->{ new MaterialAlertDialogBuilder(v.getContext())
                .setTitle("Remove from Wishlist")
                .setMessage("Are you sure you want to remove" + currentProduct.getProduct_name() + " from your wishlist?")
                .setCancelable(false)
                .setPositiveButton("Remove", (d, which) -> {
                    db=context.openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
                    sharedPreferences=context.getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
                    db.delete("WISHLIST", "PRODUCT_ID=? AND USER_ID=?",new String[]{String.valueOf(currentProduct.getProduct_id()), String.valueOf(sharedPreferences.getInt(ConstantName.COLUMN_ID,-1))});
                    Intent intent = new Intent(context, WishlistActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                    context.startActivity(intent);
                    Toast.makeText(context, "Removed from Wishlist", Toast.LENGTH_SHORT).show();
                    if (context instanceof android.app.Activity) {
                        ((android.app.Activity) context).finish();
                        ((android.app.Activity) context).overridePendingTransition(0, 0);
                    }

                })
                .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                .show();

        return true;
        }
        );
    }

    @Override
    public int getItemCount() {
        return wishlistArrayList.size();
    }


}
