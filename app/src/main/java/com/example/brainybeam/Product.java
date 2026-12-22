package com.example.brainybeam;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Product  implements Parcelable {
    private int product_id;
    private int subcategory_id;
    private String product_name;
    private String product_desc;
    private int product_image;
    private int originalPrice;
    private int discountPrice;

    public Product() {
    }

    public Product(String product_name, int product_image, String product_desc, int originalPrice, int discountPrice, int subcategory_id) {
        this.product_name = product_name;
        this.product_image = product_image;
        this.product_desc = product_desc;
        this.originalPrice = originalPrice;
        this.discountPrice = discountPrice;
        this.subcategory_id = subcategory_id;
    }

    protected Product(Parcel in) {
        product_id = in.readInt();
        subcategory_id = in.readInt();
        product_name = in.readString();
        product_desc = in.readString();
        product_image = in.readInt();
        originalPrice = in.readInt();
        discountPrice = in.readInt();
    }

    public static final Creator<Product> CREATOR = new Creator<Product>() {
        @Override
        public Product createFromParcel(Parcel in) {
            return new Product(in);
        }

        @Override
        public Product[] newArray(int size) {
            return new Product[size];
        }
    };

    public int getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(int originalPrice) {
        this.originalPrice = originalPrice;
    }

    public int getDiscountPrice() {
        return discountPrice;
    }

    public void setDiscountPrice(int discountPrice) {
        this.discountPrice = discountPrice;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getProduct_image() {
        return product_image;
    }

    public void setProduct_image(int product_image) {
        this.product_image = product_image;
    }

    public String getProduct_desc() {
        return product_desc;
    }

    public void setProduct_desc(String product_desc) {
        this.product_desc = product_desc;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getSubcategory_id() {
        return subcategory_id;
    }

    public void setSubcategory_id(int subcategory_id) {
        this.subcategory_id = subcategory_id;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(product_id);
        dest.writeInt(subcategory_id);
        dest.writeString(product_name);
        dest.writeString(product_desc);
        dest.writeInt(product_image);
        dest.writeInt(originalPrice);
        dest.writeInt(discountPrice);
    }
}
