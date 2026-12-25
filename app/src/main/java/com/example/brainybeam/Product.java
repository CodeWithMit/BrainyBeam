package com.example.brainybeam;
public class Product   {
    private int product_id;
    private int subcategory_id;
    private String product_name;
    private String product_desc;
    private int product_image;
    private int originalPrice;
    private int discountPrice;

    public Product(String product_name, int product_image, String product_desc, int originalPrice, int discountPrice, int subcategory_id) {
        this.product_name = product_name;
        this.product_image = product_image;
        this.product_desc = product_desc;
        this.originalPrice = originalPrice;
        this.discountPrice = discountPrice;
        this.subcategory_id = subcategory_id;
    }
    public  Product(){
    }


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

}
