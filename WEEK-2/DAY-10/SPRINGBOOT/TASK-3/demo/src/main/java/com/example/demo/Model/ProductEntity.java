package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;

@Entity 
@Table (name="products")
public class ProductEntity {
    @GeneratedValue 
    private Integer id;
    @Column (nullable=false)
    private String product_name;
    @Column (nullable=false)
    private String category;
    @Column (nullable=false)
    private String brand;
    @Column (nullable=false)
    private Double price;
    @Column (nullable=false)
    private int quantity;
    @Column (nullable=false)
    private String supplier_name;
    private Boolean availability;

    public ProductEntity(Boolean availability, String brand, String category, Integer id, Double price, String product_name, int quantity, String supplier_name) {
        this.availability = availability;
        this.brand = brand;
        this.category = category;
        this.id = id;
        this.price = price;
        this.product_name = product_name;
        this.quantity = quantity;
        this.supplier_name = supplier_name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSupplier_name() {
        return supplier_name;
    }

    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }

    public Boolean getAvailability() {
        return availability;
    }

    public void setAvailability(Boolean availability) {
        this.availability = availability;
    }

}
