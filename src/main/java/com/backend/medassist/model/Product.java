package com.backend.medassist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "product")
public class Product {
    @Id
    private String productid;
    private String productname;
    private String uses;
    private String sideeffects;
    private String imageurl;
    private String manufacturer;

    public Product() {
    }

    public Product(String productid, String productname, String uses, String sideeffects, String imageurl, String manufacturer) {
        this.productid = productid;
        this.productname = productname;
        this.uses = uses;
        this.sideeffects = sideeffects;
        this.imageurl = imageurl;
        this.manufacturer = manufacturer;
    }

    public String getProductid() {
        return productid;
    }

    public void setProductid(String productid) {
        this.productid = productid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getUses() {
        return uses;
    }

    public void setUses(String uses) {
        this.uses = uses;
    }

    public String getSideeffects() {
        return sideeffects;
    }

    public void setSideeffects(String sideeffects) {
        this.sideeffects = sideeffects;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
}
